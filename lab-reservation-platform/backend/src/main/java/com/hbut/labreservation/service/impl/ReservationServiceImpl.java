package com.hbut.labreservation.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hbut.labreservation.dto.ReservationDTO;
import com.hbut.labreservation.entity.CourseSchedule;
import com.hbut.labreservation.entity.Laboratory;
import com.hbut.labreservation.entity.Reservation;
import com.hbut.labreservation.mapper.CourseScheduleMapper;
import com.hbut.labreservation.mapper.LaboratoryMapper;
import com.hbut.labreservation.mapper.ReservationMapper;
import com.hbut.labreservation.service.NotificationService;
import com.hbut.labreservation.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import cn.hutool.core.util.IdUtil;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 预约服务实现类
 */
@Service
public class ReservationServiceImpl extends ServiceImpl<ReservationMapper, Reservation> implements ReservationService {
    
    @Autowired
    private ReservationMapper reservationMapper;
    
    @Autowired
    private LaboratoryMapper laboratoryMapper;
    
    @Autowired
    private CourseScheduleMapper courseScheduleMapper;
    
    @Autowired
    private NotificationService notificationService;
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Reservation createReservation(Long userId, ReservationDTO dto) {
        // 检查冲突
        String conflictMsg = checkConflict(dto, null);
        if (conflictMsg != null) {
            throw new RuntimeException(conflictMsg);
        }
        
        // 验证实验室是否存在且可用
        Laboratory lab = laboratoryMapper.selectById(dto.getLabId());
        if (lab == null || lab.getDeleted() == 1) {
            throw new RuntimeException("实验室不存在");
        }
        if (lab.getStatus() == 0) {
            throw new RuntimeException("实验室当前不可用");
        }
        
        // 检查时间是否在实验室开放时间内
        if (dto.getStartTime().isBefore(lab.getOpenTime()) || dto.getEndTime().isAfter(lab.getCloseTime())) {
            throw new RuntimeException("预约时间超出实验室开放时间");
        }
        
        // 创建预约记录
        Reservation reservation = new Reservation();
        reservation.setReservationNo("RES" + IdUtil.getSnowflakeNextId());
        reservation.setUserId(userId);
        reservation.setLabId(dto.getLabId());
        if (dto.getEquipmentIds() != null && !dto.getEquipmentIds().isEmpty()) {
            String equipmentIds = dto.getEquipmentIds().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(","));
            reservation.setEquipmentIds(equipmentIds);
        }
        reservation.setReservationDate(dto.getReservationDate());
        reservation.setStartTime(dto.getStartTime());
        reservation.setEndTime(dto.getEndTime());
        reservation.setPurpose(dto.getPurpose());
        reservation.setStatus("pending");
        reservation.setRemark(dto.getRemark());
        
        save(reservation);
        
        // 发送通知
        notificationService.sendReservationNotification(userId, reservation.getId(), "您的预约申请已提交，等待审核");
        
        return reservation;
    }
    
    @Override
    public String checkConflict(ReservationDTO dto, Long excludeId) {
        // 1. 检查与已有预约的时间冲突
        List<Reservation> timeConflicts = reservationMapper.checkTimeConflict(
            dto.getLabId(), 
            dto.getReservationDate(), 
            dto.getStartTime(), 
            dto.getEndTime(), 
            excludeId
        );
        if (!timeConflicts.isEmpty()) {
            return "该时间段与已有预约冲突";
        }
        
        // 2. 检查与课程表的时间冲突
        DayOfWeek dayOfWeek = dto.getReservationDate().getDayOfWeek();
        int weekDay = dayOfWeek.getValue(); // 1=Monday, 7=Sunday
        
        List<CourseSchedule> courseConflicts = courseScheduleMapper.checkCourseConflict(
            dto.getLabId(),
            dto.getReservationDate(),
            dto.getStartTime(),
            dto.getEndTime()
        );
        if (!courseConflicts.isEmpty()) {
            // 检查是否在当前学期和周次范围内
            for (CourseSchedule course : courseConflicts) {
                if (course.getWeekDay() == weekDay) {
                    // 这里应该还要检查当前日期是否在课程的周次范围内
                    // 简化处理：如果有相同星期几的课程，认为冲突
                    if (isTimeOverlap(dto.getStartTime(), dto.getEndTime(), 
                                     course.getStartTime(), course.getEndTime())) {
                        return "该时间段与课程表冲突：" + course.getCourseName();
                    }
                }
            }
        }
        
        // 3. 检查设备冲突
        if (dto.getEquipmentIds() != null && !dto.getEquipmentIds().isEmpty()) {
            List<Reservation> equipmentConflicts = reservationMapper.checkEquipmentConflict(
                dto.getEquipmentIds(),
                dto.getReservationDate(),
                dto.getStartTime(),
                dto.getEndTime(),
                excludeId
            );
            if (!equipmentConflicts.isEmpty()) {
                return "所选设备在该时间段已被预约";
            }
        }
        
        return null; // 无冲突
    }
    
    /**
     * 检查两个时间段是否重叠
     */
    private boolean isTimeOverlap(LocalTime start1, LocalTime end1, LocalTime start2, LocalTime end2) {
        return !start1.isAfter(end2) && !start2.isAfter(end1);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean approveReservation(Long reservationId, Long approverId, boolean approved, String remark) {
        Reservation reservation = getById(reservationId);
        if (reservation == null) {
            throw new RuntimeException("预约记录不存在");
        }
        if (!"pending".equals(reservation.getStatus())) {
            throw new RuntimeException("该预约已处理，无法重复审核");
        }
        
        reservation.setStatus(approved ? "approved" : "rejected");
        reservation.setApproverId(approverId);
        reservation.setApproveTime(LocalDateTime.now());
        reservation.setRemark(remark);
        
        boolean result = updateById(reservation);
        
        // 发送通知
        String message = approved ? "您的预约申请已通过审核" : "您的预约申请未通过审核：" + remark;
        notificationService.sendReservationNotification(reservation.getUserId(), reservationId, message);
        
        return result;
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean cancelReservation(Long reservationId, Long userId) {
        Reservation reservation = getById(reservationId);
        if (reservation == null) {
            throw new RuntimeException("预约记录不存在");
        }
        if (!reservation.getUserId().equals(userId)) {
            throw new RuntimeException("无权取消他人预约");
        }
        if (!"pending".equals(reservation.getStatus()) && !"approved".equals(reservation.getStatus())) {
            throw new RuntimeException("该预约状态不允许取消");
        }
        
        reservation.setStatus("cancelled");
        return updateById(reservation);
    }
}


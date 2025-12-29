package com.hbut.labreservation.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hbut.labreservation.common.Result;
import com.hbut.labreservation.entity.Reservation;
import com.hbut.labreservation.mapper.ReservationMapper;
import com.hbut.labreservation.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 统计分析控制器
 */
@RestController
@RequestMapping("/statistics")
@CrossOrigin
public class StatisticsController {
    
    @Autowired
    private ReservationMapper reservationMapper;
    
    @Autowired
    private ReservationService reservationService;
    
    /**
     * 获取预约统计
     */
    @GetMapping("/reservation")
    public Result<Map<String, Object>> getReservationStatistics(
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            HttpServletRequest request) {
        try {
            LambdaQueryWrapper<Reservation> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Reservation::getDeleted, 0);
            
            if (startDate != null && !startDate.isEmpty()) {
                wrapper.ge(Reservation::getReservationDate, LocalDate.parse(startDate));
            }
            if (endDate != null && !endDate.isEmpty()) {
                wrapper.le(Reservation::getReservationDate, LocalDate.parse(endDate));
            }
            
            List<Reservation> allReservations = reservationMapper.selectList(wrapper);
            
            Map<String, Object> result = new HashMap<>();
            result.put("total", allReservations.size());
            result.put("pending", allReservations.stream().filter(r -> "pending".equals(r.getStatus())).count());
            result.put("approved", allReservations.stream().filter(r -> "approved".equals(r.getStatus())).count());
            result.put("rejected", allReservations.stream().filter(r -> "rejected".equals(r.getStatus())).count());
            result.put("cancelled", allReservations.stream().filter(r -> "cancelled".equals(r.getStatus())).count());
            result.put("completed", allReservations.stream().filter(r -> "completed".equals(r.getStatus())).count());
            
            return Result.success(result);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 获取实验室使用率统计
     */
    @GetMapping("/lab-usage")
    public Result<List<Map<String, Object>>> getLabUsageStatistics(
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {
        try {
            // 这里应该实现按实验室分组的统计
            // 简化处理，返回空列表
            return Result.success(List.of());
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}


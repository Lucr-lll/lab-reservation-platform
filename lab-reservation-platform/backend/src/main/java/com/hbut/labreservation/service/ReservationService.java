package com.hbut.labreservation.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hbut.labreservation.dto.ReservationDTO;
import com.hbut.labreservation.entity.Reservation;

public interface ReservationService extends IService<Reservation> {
    /**
     * 创建预约
     */
    Reservation createReservation(Long userId, ReservationDTO dto);
    
    /**
     * 检查冲突
     */
    String checkConflict(ReservationDTO dto, Long excludeId);
    
    /**
     * 审核预约
     */
    boolean approveReservation(Long reservationId, Long approverId, boolean approved, String remark);
    
    /**
     * 取消预约
     */
    boolean cancelReservation(Long reservationId, Long userId);
}


package com.hbut.labreservation.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hbut.labreservation.entity.Notification;

public interface NotificationService extends IService<Notification> {
    /**
     * 发送预约通知
     */
    void sendReservationNotification(Long userId, Long reservationId, String message);
    
    /**
     * 发送系统通知
     */
    void sendSystemNotification(Long userId, String title, String content);
    
    /**
     * 标记为已读
     */
    boolean markAsRead(Long notificationId, Long userId);
}


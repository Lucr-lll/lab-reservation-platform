package com.hbut.labreservation.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hbut.labreservation.entity.Notification;
import com.hbut.labreservation.mapper.NotificationMapper;
import com.hbut.labreservation.service.NotificationService;
import org.springframework.stereotype.Service;

/**
 * 通知服务实现类
 */
@Service
public class NotificationServiceImpl extends ServiceImpl<NotificationMapper, Notification> implements NotificationService {
    
    @Override
    public void sendReservationNotification(Long userId, Long reservationId, String message) {
        Notification notification = new Notification();
        notification.setUserId(userId);
        notification.setTitle("预约通知");
        notification.setContent(message);
        notification.setType("reservation");
        notification.setRelatedId(reservationId);
        notification.setIsRead(0);
        save(notification);
    }
    
    @Override
    public void sendSystemNotification(Long userId, String title, String content) {
        Notification notification = new Notification();
        notification.setUserId(userId);
        notification.setTitle(title);
        notification.setContent(content);
        notification.setType("system");
        notification.setIsRead(0);
        save(notification);
    }
    
    @Override
    public boolean markAsRead(Long notificationId, Long userId) {
        Notification notification = getById(notificationId);
        if (notification != null && notification.getUserId().equals(userId)) {
            notification.setIsRead(1);
            return updateById(notification);
        }
        return false;
    }
}


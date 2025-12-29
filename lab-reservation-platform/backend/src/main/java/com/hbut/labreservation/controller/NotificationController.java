package com.hbut.labreservation.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hbut.labreservation.common.Result;
import com.hbut.labreservation.entity.Notification;
import com.hbut.labreservation.service.NotificationService;
import com.hbut.labreservation.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;

/**
 * 通知控制器
 */
@RestController
@RequestMapping("/notification")
@CrossOrigin
public class NotificationController {
    
    @Autowired
    private NotificationService notificationService;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    /**
     * 获取我的通知列表
     */
    @GetMapping("/my")
    public Result<Page<Notification>> getMyNotifications(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            HttpServletRequest request) {
        try {
            String token = request.getHeader("Authorization");
            if (token == null || !token.startsWith("Bearer ")) {
                return Result.error(401, "未登录");
            }
            token = token.substring(7);
            Long userId = jwtUtil.getUserIdFromToken(token);
            
            Page<Notification> page = new Page<>(current, size);
            LambdaQueryWrapper<Notification> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Notification::getUserId, userId);
            wrapper.orderByDesc(Notification::getCreateTime);
            
            Page<Notification> result = notificationService.page(page, wrapper);
            return Result.success(result);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 标记为已读
     */
    @PostMapping("/read/{id}")
    public Result<String> markAsRead(@PathVariable Long id, HttpServletRequest request) {
        try {
            String token = request.getHeader("Authorization");
            if (token == null || !token.startsWith("Bearer ")) {
                return Result.error(401, "未登录");
            }
            token = token.substring(7);
            Long userId = jwtUtil.getUserIdFromToken(token);
            
            notificationService.markAsRead(id, userId);
            return Result.success("标记成功");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 获取未读通知数量
     */
    @GetMapping("/unread-count")
    public Result<Long> getUnreadCount(HttpServletRequest request) {
        try {
            String token = request.getHeader("Authorization");
            if (token == null || !token.startsWith("Bearer ")) {
                return Result.error(401, "未登录");
            }
            token = token.substring(7);
            Long userId = jwtUtil.getUserIdFromToken(token);
            
            LambdaQueryWrapper<Notification> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Notification::getUserId, userId);
            wrapper.eq(Notification::getIsRead, 0);
            long count = notificationService.count(wrapper);
            return Result.success(count);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}


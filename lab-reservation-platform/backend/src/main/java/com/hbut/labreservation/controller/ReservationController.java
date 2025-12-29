package com.hbut.labreservation.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hbut.labreservation.common.Result;
import com.hbut.labreservation.dto.ReservationDTO;
import com.hbut.labreservation.entity.Reservation;
import com.hbut.labreservation.service.ReservationService;
import com.hbut.labreservation.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

/**
 * 预约控制器
 */
@RestController
@RequestMapping("/reservation")
@CrossOrigin
public class ReservationController {
    
    @Autowired
    private ReservationService reservationService;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    /**
     * 创建预约
     */
    @PostMapping("/create")
    public Result<Reservation> createReservation(@Valid @RequestBody ReservationDTO dto, HttpServletRequest request) {
        try {
            String token = request.getHeader("Authorization");
            if (token == null || !token.startsWith("Bearer ")) {
                return Result.error(401, "未登录");
            }
            token = token.substring(7);
            Long userId = jwtUtil.getUserIdFromToken(token);
            
            Reservation reservation = reservationService.createReservation(userId, dto);
            return Result.success(reservation);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 检查冲突
     */
    @PostMapping("/check-conflict")
    public Result<String> checkConflict(@RequestBody ReservationDTO dto) {
        try {
            String conflictMsg = reservationService.checkConflict(dto, null);
            if (conflictMsg != null) {
                return Result.error(conflictMsg);
            }
            return Result.success("无冲突，可以预约");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 查询我的预约
     */
    @GetMapping("/my")
    public Result<Page<Reservation>> getMyReservations(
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
            
            Page<Reservation> page = new Page<>(current, size);
            LambdaQueryWrapper<Reservation> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Reservation::getUserId, userId);
            wrapper.orderByDesc(Reservation::getCreateTime);
            
            Page<Reservation> result = reservationService.page(page, wrapper);
            return Result.success(result);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 取消预约
     */
    @PostMapping("/cancel/{id}")
    public Result<String> cancelReservation(@PathVariable Long id, HttpServletRequest request) {
        try {
            String token = request.getHeader("Authorization");
            if (token == null || !token.startsWith("Bearer ")) {
                return Result.error(401, "未登录");
            }
            token = token.substring(7);
            Long userId = jwtUtil.getUserIdFromToken(token);
            
            reservationService.cancelReservation(id, userId);
            return Result.success("取消成功");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    
    /**
     * 审核预约（管理员）
     */
    @PostMapping("/approve/{id}")
    public Result<String> approveReservation(
            @PathVariable Long id,
            @RequestParam Boolean approved,
            @RequestParam(required = false) String remark,
            HttpServletRequest request) {
        try {
            String token = request.getHeader("Authorization");
            if (token == null || !token.startsWith("Bearer ")) {
                return Result.error(401, "未登录");
            }
            token = token.substring(7);
            Long approverId = jwtUtil.getUserIdFromToken(token);
            
            reservationService.approveReservation(id, approverId, approved, remark);
            return Result.success(approved ? "审核通过" : "审核拒绝");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}


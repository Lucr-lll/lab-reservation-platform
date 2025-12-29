package com.hbut.labreservation.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hbut.labreservation.common.Result;
import com.hbut.labreservation.entity.Laboratory;
import com.hbut.labreservation.service.LaboratoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 实验室控制器
 */
@RestController
@RequestMapping("/laboratory")
@CrossOrigin
public class LaboratoryController {
    
    @Autowired
    private LaboratoryService laboratoryService;
    
    /**
     * 分页查询实验室
     */
    @GetMapping("/list")
    public Result<Page<Laboratory>> list(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String keyword) {
        Page<Laboratory> page = new Page<>(current, size);
        LambdaQueryWrapper<Laboratory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Laboratory::getDeleted, 0);
        wrapper.eq(Laboratory::getStatus, 1);
        
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.and(w -> w.like(Laboratory::getLabName, keyword)
                    .or().like(Laboratory::getLabCode, keyword)
                    .or().like(Laboratory::getLocation, keyword));
        }
        
        wrapper.orderByDesc(Laboratory::getCreateTime);
        Page<Laboratory> result = laboratoryService.page(page, wrapper);
        return Result.success(result);
    }
    
    /**
     * 根据ID查询实验室详情
     */
    @GetMapping("/{id}")
    public Result<Laboratory> getById(@PathVariable Long id) {
        Laboratory lab = laboratoryService.getById(id);
        if (lab == null || lab.getDeleted() == 1) {
            return Result.error("实验室不存在");
        }
        return Result.success(lab);
    }
}


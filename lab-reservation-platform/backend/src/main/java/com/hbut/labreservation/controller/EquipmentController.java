package com.hbut.labreservation.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hbut.labreservation.common.Result;
import com.hbut.labreservation.entity.Equipment;
import com.hbut.labreservation.service.EquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 设备控制器
 */
@RestController
@RequestMapping("/equipment")
@CrossOrigin
public class EquipmentController {
    
    @Autowired
    private EquipmentService equipmentService;
    
    /**
     * 根据实验室ID查询设备列表
     */
    @GetMapping("/list")
    public Result<List<Equipment>> list(@RequestParam(required = false) Long labId) {
        LambdaQueryWrapper<Equipment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Equipment::getDeleted, 0);
        wrapper.eq(Equipment::getStatus, 1);
        
        if (labId != null) {
            wrapper.eq(Equipment::getLabId, labId);
        }
        
        wrapper.orderByDesc(Equipment::getCreateTime);
        List<Equipment> list = equipmentService.list(wrapper);
        return Result.success(list);
    }
}


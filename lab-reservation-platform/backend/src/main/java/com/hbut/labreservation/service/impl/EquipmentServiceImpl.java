package com.hbut.labreservation.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hbut.labreservation.entity.Equipment;
import com.hbut.labreservation.mapper.EquipmentMapper;
import com.hbut.labreservation.service.EquipmentService;
import org.springframework.stereotype.Service;

@Service
public class EquipmentServiceImpl extends ServiceImpl<EquipmentMapper, Equipment> implements EquipmentService {
}


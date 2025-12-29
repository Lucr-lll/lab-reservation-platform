package com.hbut.labreservation.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hbut.labreservation.entity.Laboratory;
import com.hbut.labreservation.mapper.LaboratoryMapper;
import com.hbut.labreservation.service.LaboratoryService;
import org.springframework.stereotype.Service;

@Service
public class LaboratoryServiceImpl extends ServiceImpl<LaboratoryMapper, Laboratory> implements LaboratoryService {
}


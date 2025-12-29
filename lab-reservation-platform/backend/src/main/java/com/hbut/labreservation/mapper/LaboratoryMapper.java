package com.hbut.labreservation.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hbut.labreservation.entity.Laboratory;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LaboratoryMapper extends BaseMapper<Laboratory> {
}


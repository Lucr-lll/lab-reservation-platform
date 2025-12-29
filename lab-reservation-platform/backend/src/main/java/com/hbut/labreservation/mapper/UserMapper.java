package com.hbut.labreservation.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hbut.labreservation.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}


package com.hbut.labreservation.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hbut.labreservation.entity.User;

public interface UserService extends IService<User> {
    /**
     * 根据用户名查找用户
     */
    User findByUsername(String username);
    
    /**
     * 用户登录
     */
    String login(String username, String password);
    
    /**
     * 用户注册
     */
    boolean register(User user);
}


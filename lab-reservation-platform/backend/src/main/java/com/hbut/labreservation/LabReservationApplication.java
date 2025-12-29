package com.hbut.labreservation;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 实验室智能预约平台启动类
 */
@SpringBootApplication
@MapperScan("com.hbut.labreservation.mapper")
public class LabReservationApplication {
    public static void main(String[] args) {
        SpringApplication.run(LabReservationApplication.class, args);
    }
}


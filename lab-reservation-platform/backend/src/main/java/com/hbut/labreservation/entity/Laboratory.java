package com.hbut.labreservation.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * 实验室实体类
 */
@Data
@TableName("laboratory")
public class Laboratory implements Serializable {
    private static final long serialVersionUID = 1L;
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String labName;
    private String labCode;
    private String location;
    private Integer capacity;
    private String description;
    private Integer status; // 0-不可用，1-可用
    private LocalTime openTime;
    private LocalTime closeTime;
    
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    
    @TableLogic
    private Integer deleted;
}


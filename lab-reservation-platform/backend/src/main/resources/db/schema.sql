-- 实验室智能预约平台数据库设计

-- 创建数据库
CREATE DATABASE IF NOT EXISTS lab_reservation DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE lab_reservation;

-- 用户表
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` varchar(50) NOT NULL COMMENT '用户名',
  `password` varchar(255) NOT NULL COMMENT '密码（加密）',
  `real_name` varchar(50) NOT NULL COMMENT '真实姓名',
  `email` varchar(100) DEFAULT NULL COMMENT '邮箱',
  `phone` varchar(20) DEFAULT NULL COMMENT '手机号',
  `role` varchar(20) NOT NULL COMMENT '角色：admin-管理员，teacher-教师，student-学生',
  `status` tinyint(1) DEFAULT '1' COMMENT '状态：0-禁用，1-启用',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除：0-未删除，1-已删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`),
  KEY `idx_role` (`role`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 实验室表
DROP TABLE IF EXISTS `laboratory`;
CREATE TABLE `laboratory` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '实验室ID',
  `lab_name` varchar(100) NOT NULL COMMENT '实验室名称',
  `lab_code` varchar(50) NOT NULL COMMENT '实验室编号',
  `location` varchar(200) DEFAULT NULL COMMENT '位置',
  `capacity` int(11) DEFAULT '0' COMMENT '容量（人数）',
  `description` text COMMENT '描述',
  `status` tinyint(1) DEFAULT '1' COMMENT '状态：0-不可用，1-可用',
  `open_time` time DEFAULT NULL COMMENT '开放开始时间',
  `close_time` time DEFAULT NULL COMMENT '开放结束时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_lab_code` (`lab_code`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='实验室表';

-- 设备表
DROP TABLE IF EXISTS `equipment`;
CREATE TABLE `equipment` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '设备ID',
  `equipment_name` varchar(100) NOT NULL COMMENT '设备名称',
  `equipment_code` varchar(50) NOT NULL COMMENT '设备编号',
  `lab_id` bigint(20) DEFAULT NULL COMMENT '所属实验室ID',
  `equipment_type` varchar(50) DEFAULT NULL COMMENT '设备类型',
  `specification` varchar(200) DEFAULT NULL COMMENT '规格型号',
  `description` text COMMENT '描述',
  `status` tinyint(1) DEFAULT '1' COMMENT '状态：0-不可用，1-可用',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_equipment_code` (`equipment_code`),
  KEY `idx_lab_id` (`lab_id`),
  KEY `idx_status` (`status`),
  CONSTRAINT `fk_equipment_lab` FOREIGN KEY (`lab_id`) REFERENCES `laboratory` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='设备表';

-- 课程表
DROP TABLE IF EXISTS `course_schedule`;
CREATE TABLE `course_schedule` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '课程ID',
  `course_name` varchar(100) NOT NULL COMMENT '课程名称',
  `course_code` varchar(50) NOT NULL COMMENT '课程编号',
  `teacher_id` bigint(20) DEFAULT NULL COMMENT '授课教师ID',
  `lab_id` bigint(20) DEFAULT NULL COMMENT '实验室ID',
  `week_day` tinyint(1) DEFAULT NULL COMMENT '星期几（1-7，1代表周一）',
  `start_time` time NOT NULL COMMENT '开始时间',
  `end_time` time NOT NULL COMMENT '结束时间',
  `start_week` int(11) DEFAULT NULL COMMENT '开始周次',
  `end_week` int(11) DEFAULT NULL COMMENT '结束周次',
  `semester` varchar(20) DEFAULT NULL COMMENT '学期（如：2024-2025-1）',
  `description` text COMMENT '描述',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  KEY `idx_lab_id` (`lab_id`),
  KEY `idx_teacher_id` (`teacher_id`),
  KEY `idx_semester` (`semester`),
  CONSTRAINT `fk_course_lab` FOREIGN KEY (`lab_id`) REFERENCES `laboratory` (`id`),
  CONSTRAINT `fk_course_teacher` FOREIGN KEY (`teacher_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程表';

-- 预约表
DROP TABLE IF EXISTS `reservation`;
CREATE TABLE `reservation` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '预约ID',
  `reservation_no` varchar(50) NOT NULL COMMENT '预约编号',
  `user_id` bigint(20) NOT NULL COMMENT '预约人ID',
  `lab_id` bigint(20) NOT NULL COMMENT '实验室ID',
  `equipment_ids` varchar(500) DEFAULT NULL COMMENT '设备ID列表（多个用逗号分隔）',
  `reservation_date` date NOT NULL COMMENT '预约日期',
  `start_time` time NOT NULL COMMENT '开始时间',
  `end_time` time NOT NULL COMMENT '结束时间',
  `purpose` varchar(500) DEFAULT NULL COMMENT '用途说明',
  `status` varchar(20) DEFAULT 'pending' COMMENT '状态：pending-待审核，approved-已批准，rejected-已拒绝，cancelled-已取消，completed-已完成',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `approver_id` bigint(20) DEFAULT NULL COMMENT '审核人ID',
  `approve_time` datetime DEFAULT NULL COMMENT '审核时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_reservation_no` (`reservation_no`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_lab_id` (`lab_id`),
  KEY `idx_reservation_date` (`reservation_date`),
  KEY `idx_status` (`status`),
  CONSTRAINT `fk_reservation_user` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`),
  CONSTRAINT `fk_reservation_lab` FOREIGN KEY (`lab_id`) REFERENCES `laboratory` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预约表';

-- 通知表
DROP TABLE IF EXISTS `notification`;
CREATE TABLE `notification` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '通知ID',
  `user_id` bigint(20) NOT NULL COMMENT '接收人ID',
  `title` varchar(200) NOT NULL COMMENT '标题',
  `content` text NOT NULL COMMENT '内容',
  `type` varchar(20) DEFAULT 'system' COMMENT '类型：system-系统通知，reservation-预约通知',
  `related_id` bigint(20) DEFAULT NULL COMMENT '关联ID（如预约ID）',
  `is_read` tinyint(1) DEFAULT '0' COMMENT '是否已读：0-未读，1-已读',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_is_read` (`is_read`),
  CONSTRAINT `fk_notification_user` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='通知表';

-- 操作手册表
DROP TABLE IF EXISTS `manual`;
CREATE TABLE `manual` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '手册ID',
  `title` varchar(200) NOT NULL COMMENT '标题',
  `content` text COMMENT '内容',
  `file_path` varchar(500) DEFAULT NULL COMMENT '文件路径',
  `type` varchar(50) DEFAULT NULL COMMENT '类型：equipment-设备手册，lab-实验室手册',
  `related_id` bigint(20) DEFAULT NULL COMMENT '关联ID',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint(1) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='操作手册表';

-- 初始化数据：管理员账户（密码：admin123，已加密）
INSERT INTO `user` (`username`, `password`, `real_name`, `role`, `status`) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iwK8pLNm', '系统管理员', 'admin', 1);


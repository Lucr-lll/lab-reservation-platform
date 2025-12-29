-- 初始化测试数据

USE lab_reservation;

-- 插入测试用户（密码均为：123456，已使用BCrypt加密）
-- 教师账户
INSERT INTO `user` (`username`, `password`, `real_name`, `email`, `phone`, `role`, `status`) VALUES
('teacher1', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iwK8pLNm', '张教授', 'teacher1@example.com', '13800138001', 'teacher', 1),
('teacher2', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iwK8pLNm', '李老师', 'teacher2@example.com', '13800138002', 'teacher', 1);

-- 学生账户
INSERT INTO `user` (`username`, `password`, `real_name`, `email`, `phone`, `role`, `status`) VALUES
('student1', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iwK8pLNm', '王同学', 'student1@example.com', '13900139001', 'student', 1),
('student2', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iwK8pLNm', '赵同学', 'student2@example.com', '13900139002', 'student', 1);

-- 插入实验室数据
INSERT INTO `laboratory` (`lab_name`, `lab_code`, `location`, `capacity`, `description`, `status`, `open_time`, `close_time`) VALUES
('计算机实验室1', 'LAB-001', '教学楼A座301', 40, '配备高性能计算机，适合编程实践课程', 1, '08:00:00', '22:00:00'),
('物理实验室', 'LAB-002', '实验楼B座201', 30, '物理实验专用实验室', 1, '08:00:00', '20:00:00'),
('化学实验室', 'LAB-003', '实验楼B座301', 25, '化学实验专用，配备通风系统', 1, '08:00:00', '18:00:00'),
('电子电路实验室', 'LAB-004', '实验楼C座101', 35, '电子电路设计与测试', 1, '08:00:00', '21:00:00');

-- 插入设备数据
INSERT INTO `equipment` (`equipment_name`, `equipment_code`, `lab_id`, `equipment_type`, `specification`, `description`, `status`) VALUES
('示波器', 'EQ-001', 4, '测试仪器', 'TDS2012C', '数字示波器', 1),
('信号发生器', 'EQ-002', 4, '测试仪器', 'AFG3022C', '函数信号发生器', 1),
('万用表', 'EQ-003', 4, '测试仪器', 'FLUKE 87V', '数字万用表', 1),
('显微镜', 'EQ-004', 2, '光学仪器', 'CX23', '生物显微镜', 1),
('天平', 'EQ-005', 3, '测量仪器', 'AL104', '电子天平', 1);


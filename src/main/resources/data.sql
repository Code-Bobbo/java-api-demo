-- 插入测试用户数据
INSERT INTO users (username, email, password, real_name, phone, status, create_time, update_time) VALUES
('admin', 'admin@example.com', '123456', '管理员', '13800138000', 1, NOW(), NOW()),
('user1', 'user1@example.com', '123456', '用户一', '13800138001', 1, NOW(), NOW()),
('user2', 'user2@example.com', '123456', '用户二', '13800138002', 1, NOW(), NOW()),
('user3', 'user3@example.com', '123456', '用户三', '13800138003', 0, NOW(), NOW());


-- Insert sample courses
INSERT INTO courses (name, credits, lecturer, image) VALUES 
('Java Spring Boot', 3, 'Mr A', 'https://images.viblo.asia/49a551e1-b2d0-41f4-afc1-ebb00dae3dd4.png'),
('Database MySQL', 3, 'Mr B', 'https://topdev.vn/blog/wp-content/uploads/2021/02/mysql.jpg');

-- Insert student account with password '123' (BCrypt encoded)
INSERT INTO students (username, password, email, role) VALUES 
('student', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcg7b3XeKeUxWDeaIFst7P0L9He', 'student@example.com', 'STUDENT');

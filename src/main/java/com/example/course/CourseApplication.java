package com.example.course;

import com.example.course.model.Course;
import com.example.course.model.Student;
import com.example.course.repository.CourseRepository;
import com.example.course.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class CourseApplication {

	public static void main(String[] args) {
		SpringApplication.run(CourseApplication.class, args);
	}

	@Bean
	public CommandLineRunner dataLoader(CourseRepository courseRepository, StudentRepository studentRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			if (courseRepository.count() == 0) {
				courseRepository.save(new Course(null, "Lập trình Java", 3, "Thầy A", "https://via.placeholder.com/500x300?text=Java"));
				courseRepository.save(new Course(null, "Cơ sở dữ liệu", 4, "Cô B", "https://via.placeholder.com/500x300?text=Database"));
				courseRepository.save(new Course(null, "Mạng máy tính", 3, "Thầy C", "https://via.placeholder.com/500x300?text=Network"));
				courseRepository.save(new Course(null, "Web nâng cao", 3, "Cô D", "https://via.placeholder.com/500x300?text=Web"));
				courseRepository.save(new Course(null, "Xử lý ảnh", 2, "Thầy E", "https://via.placeholder.com/500x300?text=Image"));
			}
			if (studentRepository.findByUsername("student").isEmpty()) {
				studentRepository.save(new Student("student", passwordEncoder.encode("123"), "student@example.com", "STUDENT"));
			}
		};
	}

}

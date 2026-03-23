package com.example.course.config;

import com.example.course.model.Course;
import com.example.course.model.Student;
import com.example.course.repository.CourseRepository;
import com.example.course.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Check if student already exists
        if (studentRepository.findByUsername("student").isEmpty()) {
            Student student = new Student();
            student.setUsername("student");
            student.setPassword(passwordEncoder.encode("123"));
            student.setEmail("student@example.com");
            student.setRole("STUDENT");
            studentRepository.save(student);
            System.out.println("✓ Student account created: student / 123");
        }

        // Initialize sample courses if empty
        if (courseRepository.count() == 0) {
            Course course1 = new Course();
            course1.setName("Java Spring Boot");
            course1.setCredits(3);
            course1.setLecturer("Mr A");
            course1.setImage("https://images.viblo.asia/49a551e1-b2d0-41f4-afc1-ebb00dae3dd4.png");
            courseRepository.save(course1);

            Course course2 = new Course();
            course2.setName("Database MySQL");
            course2.setCredits(3);
            course2.setLecturer("Mr B");
            course2.setImage("https://topdev.vn/blog/wp-content/uploads/2021/02/mysql.jpg");
            courseRepository.save(course2);

            System.out.println("✓ Sample courses created");
        }
    }
}

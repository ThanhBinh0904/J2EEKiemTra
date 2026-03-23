package com.example.course.controller;

import com.example.course.model.Course;
import com.example.course.model.Student;
import com.example.course.repository.CourseRepository;
import com.example.course.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import org.springframework.security.crypto.password.PasswordEncoder;
import java.security.Principal;

@Controller
public class CourseController {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentRepository studentRepository; // Đã thêm dòng này để hết lỗi log

    @GetMapping("/")
    public String index() {
        return "redirect:/home";
    }

    @GetMapping("/courses")
    public String coursesHome() {
        return "redirect:/home";
    }

    // Câu 1: Trang chủ có phân trang 5 học phần, thêm tìm kiếm
    @GetMapping("/home")
    public String home(Model model,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(required = false) String keyword) {
        Page<Course> coursePage;
        if (keyword != null && !keyword.trim().isEmpty()) {
            coursePage = courseRepository.findByNameContaining(keyword.trim(), PageRequest.of(page, 5));
            model.addAttribute("keyword", keyword);
        } else {
            coursePage = courseRepository.findAll(PageRequest.of(page, 5));
        }
        model.addAttribute("courses", coursePage);
        model.addAttribute("currentPage", page);
        return "home";
    }

    // Câu 6,7: Đăng ký học phần và danh sách học phần của sinh viên
    @GetMapping("/enroll/{courseId}")
    public String enrollCourse(@PathVariable Long courseId, Principal principal, Model model) {
        if (principal == null) {
            return "redirect:/login";
        }

        String username = principal.getName();
        Student student = studentRepository.findByUsername(username).orElse(null);
        if (student == null) {
            model.addAttribute("error", "Người dùng không tồn tại");
            return "redirect:/home";
        }

        Course course = courseRepository.findById(courseId).orElse(null);
        if (course != null && !student.getEnrolledCourses().contains(course)) {
            student.getEnrolledCourses().add(course);
            studentRepository.save(student);
        }

        return "redirect:/enroll/my-courses";
    }

    @GetMapping("/enroll/my-courses")
    public String myCourses(Principal principal, Model model) {
        if (principal == null) {
            return "redirect:/login";
        }

        Student student = studentRepository.findByUsername(principal.getName()).orElse(null);
        if (student == null) {
            return "redirect:/home";
        }

        model.addAttribute("courses", student.getEnrolledCourses());
        return "my-courses";
    }

    // Câu 2: Quản lý danh sách cho ADMIN
    @GetMapping("/admin/courses")
    public String list(Model model) {
        model.addAttribute("courses", courseRepository.findAll());
        return "admin/course-list";
    }

    @GetMapping("/admin/courses/add")
    public String addForm(Model model) {
        model.addAttribute("course", new Course());
        return "admin/course-form";
    }

    @PostMapping("/admin/courses/save")
    public String save(@ModelAttribute Course course) {
        courseRepository.save(course);
        return "redirect:/admin/courses";
    }

    @GetMapping("/admin/courses/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseRepository.findById(id).orElse(null));
        return "admin/course-form";
    }

    @GetMapping("/admin/courses/delete/{id}")
    public String delete(@PathVariable Long id) {
        courseRepository.deleteById(id);
        return "redirect:/admin/courses";
    }

    // Câu 3: Trang đăng ký sinh viên
    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("student", new Student());
        return "register";
    }

    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public String register(@ModelAttribute("student") Student student) {
        student.setPassword(passwordEncoder.encode(student.getPassword()));
        student.setRole("STUDENT");
        studentRepository.save(student);
        return "redirect:/login";
    }
}
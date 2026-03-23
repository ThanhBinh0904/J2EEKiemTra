package com.example.course.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "courses")
@Data
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int credits;
    private String lecturer;
    private String image;

    @ManyToMany(mappedBy = "enrolledCourses")
    private Set<Student> students = new HashSet<>();

    public Course() {
    }

    public Course(Long id, String name, int credits, String lecturer, String image) {
        this.id = id;
        this.name = name;
        this.credits = credits;
        this.lecturer = lecturer;
        this.image = image;
    }
}
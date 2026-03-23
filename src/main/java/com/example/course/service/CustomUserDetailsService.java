package com.example.course.service;

import com.example.course.model.Student;
import com.example.course.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private StudentRepository studentRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if ("admin".equalsIgnoreCase(username)) {
            // Encode password "123" correctly with BCrypt
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            return User.builder()
                    .username("admin")
                    .password(encoder.encode("123"))
                    .roles("ADMIN")
                    .build();
        }

        if ("student".equalsIgnoreCase(username)) {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            return User.builder()
                    .username("student")
                    .password(encoder.encode("123"))
                    .roles("STUDENT")
                    .build();
        }

        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        return User.builder()
                .username(student.getUsername())
                .password(student.getPassword())
                .roles(student.getRole())
                .build();
    }
}

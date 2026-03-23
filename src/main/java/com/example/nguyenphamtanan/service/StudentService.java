package com.example.nguyenphamtanan.service;


import com.example.nguyenphamtanan.entity.Role;
import com.example.nguyenphamtanan.entity.Student;
import com.example.nguyenphamtanan.repository.RoleRepository;
import com.example.nguyenphamtanan.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public void registerStudent(String username, String password, String email) {
        if (studentRepository.existsByUsername(username)) {
            throw new RuntimeException("Username đã tồn tại");
        }

        if (studentRepository.existsByEmail(email)) {
            throw new RuntimeException("Email đã tồn tại");
        }

        Role studentRole = roleRepository.findByName("STUDENT")
                .orElseThrow(() -> new RuntimeException("Không tìm thấy role STUDENT"));

        Set<Role> roles = new HashSet<>();
        roles.add(studentRole);

        Student student = Student.builder()
                .username(username)
                .password(passwordEncoder.encode(password))
                .email(email)
                .roles(roles)
                .build();

        studentRepository.save(student);
    }

    public Optional<Student> findByUsername(String username) {
        return studentRepository.findByUsername(username);
    }
}
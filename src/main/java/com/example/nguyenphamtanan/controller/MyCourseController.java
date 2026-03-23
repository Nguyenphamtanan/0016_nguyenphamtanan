package com.example.nguyenphamtanan.controller;

import com.example.nguyenphamtanan.entity.Enrollment;
import com.example.nguyenphamtanan.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class MyCourseController {

    private final EnrollmentService enrollmentService;

    @GetMapping("/my-courses")
    public String myCourses(Authentication authentication, Model model) {
        String username = authentication.getName();
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByUsername(username);
        model.addAttribute("enrollments", enrollments);
        return "my-courses";
    }
}
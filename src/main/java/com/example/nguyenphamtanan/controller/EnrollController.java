package com.example.nguyenphamtanan.controller;

import com.example.nguyenphamtanan.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class EnrollController {

    private final EnrollmentService enrollmentService;

    @PostMapping("/enroll/{courseId}")
    public String enrollCourse(@PathVariable Long courseId, Authentication authentication) {
        try {
            String username = authentication.getName();
            enrollmentService.enrollCourse(username, courseId);
            return "redirect:/my-courses";
        } catch (Exception e) {
            return "redirect:/home?error";
        }
    }
}
package com.example.nguyenphamtanan.controller;

import com.example.nguyenphamtanan.entity.Course;
import com.example.nguyenphamtanan.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final CourseService courseService;

    @GetMapping({"/", "/home"})
    public String home(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(required = false) String keyword,
                       Model model) {

        Page<Course> coursePage = courseService.getAllCourses(page, 5, keyword);

        model.addAttribute("coursePage", coursePage);
        model.addAttribute("keyword", keyword);

        return "home";
    }

    @RequestMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }
}
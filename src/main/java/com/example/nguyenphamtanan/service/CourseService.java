package com.example.nguyenphamtanan.service;

import com.example.nguyenphamtanan.entity.Category;
import com.example.nguyenphamtanan.entity.Course;
import com.example.nguyenphamtanan.repository.CategoryRepository;
import com.example.nguyenphamtanan.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final CategoryRepository categoryRepository;

    public Page<Course> getAllCourses(int page, int size, String keyword) {
        Pageable pageable = PageRequest.of(page, size);

        if (keyword != null && !keyword.trim().isEmpty()) {
            return courseRepository.findByNameContainingIgnoreCase(keyword, pageable);
        }

        return courseRepository.findAll(pageable);
    }

    public java.util.List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy course với id = " + id));
    }

    public java.util.List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public void saveCourse(Course course, Long categoryId) {
        if (categoryId != null) {
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy category"));
            course.setCategory(category);
        } else {
            course.setCategory(null);
        }

        courseRepository.save(course);
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }
}
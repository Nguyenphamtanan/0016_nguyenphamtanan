package com.example.nguyenphamtanan.service;

import com.example.nguyenphamtanan.entity.Course;
import com.example.nguyenphamtanan.entity.Enrollment;
import com.example.nguyenphamtanan.entity.Student;
import com.example.nguyenphamtanan.repository.CourseRepository;
import com.example.nguyenphamtanan.repository.EnrollmentRepository;
import com.example.nguyenphamtanan.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public void enrollCourse(String username, Long courseId) {
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy student"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy course"));

        if (enrollmentRepository.existsByStudentAndCourse(student, course)) {
            throw new RuntimeException("Bạn đã đăng ký học phần này rồi");
        }

        Enrollment enrollment = Enrollment.builder()
                .student(student)
                .course(course)
                .enrollDate(LocalDateTime.now())
                .build();

        enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getEnrollmentsByUsername(String username) {
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy student"));

        return enrollmentRepository.findByStudentOrderByEnrollDateDesc(student);
    }
}
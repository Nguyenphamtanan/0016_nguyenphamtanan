package com.example.nguyenphamtanan.repository;

import com.example.nguyenphamtanan.entity.Course;
import com.example.nguyenphamtanan.entity.Enrollment;
import com.example.nguyenphamtanan.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    boolean existsByStudentAndCourse(Student student, Course course);

    List<Enrollment> findByStudent(Student student);

    List<Enrollment> findByStudentOrderByEnrollDateDesc(Student student);
}
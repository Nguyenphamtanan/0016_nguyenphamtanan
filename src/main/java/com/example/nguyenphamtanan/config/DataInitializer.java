package com.example.nguyenphamtanan.config;

import com.example.nguyenphamtanan.entity.Category;
import com.example.nguyenphamtanan.entity.Course;
import com.example.nguyenphamtanan.entity.Role;
import com.example.nguyenphamtanan.entity.Student;
import com.example.nguyenphamtanan.repository.CategoryRepository;
import com.example.nguyenphamtanan.repository.CourseRepository;
import com.example.nguyenphamtanan.repository.RoleRepository;
import com.example.nguyenphamtanan.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final StudentRepository studentRepository;
    private final CategoryRepository categoryRepository;
    private final CourseRepository courseRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        Role adminRole = roleRepository.findByName("ADMIN")
                .orElseGet(() -> roleRepository.save(Role.builder().name("ADMIN").build()));

        Role studentRole = roleRepository.findByName("STUDENT")
                .orElseGet(() -> roleRepository.save(Role.builder().name("STUDENT").build()));

        if (!studentRepository.existsByUsername("admin")) {
            Set<Role> roles = new HashSet<>();
            roles.add(adminRole);

            Student admin = Student.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("123456"))
                    .email("admin@gmail.com")
                    .roles(roles)
                    .build();

            studentRepository.save(admin);
        }

        if (categoryRepository.count() == 0) {
            Category c1 = new Category();
            c1.setName("Cong nghe thong tin");
            c1 = categoryRepository.save(c1);

            Category c2 = new Category();
            c2.setName("Kinh te");
            c2 = categoryRepository.save(c2);

            Category c3 = new Category();
            c3.setName("Ngoai ngu");
            c3 = categoryRepository.save(c3);

            if (courseRepository.count() == 0) {
                List<Course> courses = List.of(
                        Course.builder()
                                .name("Java Spring Boot")
                                .image("https://via.placeholder.com/300x180?text=Spring+Boot")
                                .credits(3)
                                .lecturer("Nguyen Van A")
                                .category(c1)
                                .build(),
                        Course.builder()
                                .name("Co so du lieu")
                                .image("https://via.placeholder.com/300x180?text=Database")
                                .credits(3)
                                .lecturer("Tran Thi B")
                                .category(c1)
                                .build(),
                        Course.builder()
                                .name("Lap trinh Web")
                                .image("https://via.placeholder.com/300x180?text=Web")
                                .credits(4)
                                .lecturer("Le Van C")
                                .category(c1)
                                .build(),
                        Course.builder()
                                .name("Kinh te vi mo")
                                .image("https://via.placeholder.com/300x180?text=Economics")
                                .credits(2)
                                .lecturer("Pham Thi D")
                                .category(c2)
                                .build(),
                        Course.builder()
                                .name("Tieng Anh chuyen nganh")
                                .image("https://via.placeholder.com/300x180?text=English")
                                .credits(2)
                                .lecturer("Hoang Van E")
                                .category(c3)
                                .build(),
                        Course.builder()
                                .name("Mang may tinh")
                                .image("https://via.placeholder.com/300x180?text=Network")
                                .credits(3)
                                .lecturer("Vo Van F")
                                .category(c1)
                                .build()
                );

                courseRepository.saveAll(courses);
            }
        }
    }
}
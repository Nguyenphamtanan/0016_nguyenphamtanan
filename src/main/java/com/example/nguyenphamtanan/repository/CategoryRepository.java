package com.example.nguyenphamtanan.repository;

import com.example.nguyenphamtanan.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
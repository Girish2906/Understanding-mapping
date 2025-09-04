package com.example.Understanding.mapping.repository;

import com.example.Understanding.mapping.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category , Long> {

}
package com.example.Understanding.mapping.repository;

import com.example.Understanding.mapping.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}

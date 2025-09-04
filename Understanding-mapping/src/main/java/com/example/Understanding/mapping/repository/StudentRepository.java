package com.example.Understanding.mapping.repository;

import com.example.Understanding.mapping.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}

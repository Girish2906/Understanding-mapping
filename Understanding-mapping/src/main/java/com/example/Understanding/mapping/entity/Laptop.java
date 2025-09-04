package com.example.Understanding.mapping.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@Table( name = "jpa_laptop" )
@Data
public class Laptop {
    public Laptop() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id ;
    private String modelNumber ;
    private String brand ;

    @OneToOne
    @JoinColumn(name = "student_id"  )
    private Student student ;
}
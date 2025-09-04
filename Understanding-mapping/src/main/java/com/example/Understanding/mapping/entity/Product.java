package com.example.Understanding.mapping.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "jpa_product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    private String productName ;

    @ManyToMany(mappedBy = "products", fetch = FetchType.EAGER )
    private List<Category> categories = new ArrayList<>() ;
}

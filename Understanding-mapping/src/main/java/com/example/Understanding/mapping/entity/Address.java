package com.example.Understanding.mapping.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "jpa_address")
@NoArgsConstructor
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId ;

    private String street ;
    private String city ;
    private String country ;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    public Address(Long addressId, String street, String city, String country) {
        this.addressId = addressId;
        this.street = street;
        this.city = city;
        this.country = country;
    }
}

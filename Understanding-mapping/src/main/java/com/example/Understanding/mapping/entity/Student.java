package com.example.Understanding.mapping.entity;

import jakarta.persistence.*;
import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(
        name = "jpa_student"
)
public class Student {
    public Student() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long studentId ;
    private String studentName ;
    private String about ;
    @JoinColumn(
            name = "my_laptop_ref_id"
    )
    @OneToOne(mappedBy = "student" , cascade = CascadeType.ALL)
    private Laptop laptop ;

    @OneToMany(mappedBy = "student" , cascade = CascadeType.ALL)
    private List<Address> addressList = new ArrayList<>() ;

}

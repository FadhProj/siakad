package com.example.siakad.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Lecturer extends Person {

    @Column(unique = true)
    private Long nidn;

    private String specialization;

    @ManyToOne
    private Department department;

}
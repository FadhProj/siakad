package com.example.siakad.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class ClassGroup {

    @Id
    private String id;

    private String name;

    @ManyToOne
    private Lecturer lecturer;

    @ManyToOne
    private Course course;
}
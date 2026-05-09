package com.example.siakad.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Course {

    @Id
    private String id;

    private String name;

    private Integer credit;
}

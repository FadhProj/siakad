package com.example.siakad.model;

import java.util.List;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class StudyPlanCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String semester;

    @ManyToOne
    private Student student;

    @OneToMany(mappedBy = "studyPlanCard", cascade = CascadeType.ALL)
    private List<Enrollment> enrollments;
}

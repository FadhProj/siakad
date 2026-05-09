package com.example.siakad.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Student extends Person implements Enrollable {

    @Column(unique = true)
    private Long nim;
    
    @ManyToOne
    private Department department;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<StudyPlanCard> studyPlans = new ArrayList<>();

    @Override
    public void enroll(Enrollment enrollment) {
    }

    @Override
    public void drop(Enrollment enrollment) {
    }

}
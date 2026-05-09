package com.example.siakad.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Enrollment implements Gradable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private StudyPlanCard studyPlanCard;

    @ManyToOne
    private ClassGroup classGroup;

    private String status;

    private Double score;

    private String grade;

    

    @Override
    public void calculateGrade() {

        if(score >= 85)
            grade = "A";
        else if(score >= 70)
            grade = "B";
        else
            grade = "C";
    }

    @Override
    public boolean isPassed() {
        return score >= 60;
    }
}

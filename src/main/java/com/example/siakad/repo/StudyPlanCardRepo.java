package com.example.siakad.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.*;

import com.example.siakad.model.StudyPlanCard;

@Repository
public interface StudyPlanCardRepo
        extends JpaRepository<StudyPlanCard, Long> {

    Optional<StudyPlanCard> findByStudentIdAndSemester(
            String studentId,
            String semester);
}

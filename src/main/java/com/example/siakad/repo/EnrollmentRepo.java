package com.example.siakad.repo;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.*;

import com.example.siakad.model.Enrollment;

@Repository
public interface EnrollmentRepo
        extends JpaRepository<Enrollment, Long> {
}
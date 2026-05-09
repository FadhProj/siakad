package com.example.siakad.repo;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.*;

import com.example.siakad.model.Lecturer;

@Repository
public interface LecturerRepo 
        extends JpaRepository<Lecturer, Long> {
}

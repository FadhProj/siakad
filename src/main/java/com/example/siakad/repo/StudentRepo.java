package com.example.siakad.repo;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.*;

import com.example.siakad.model.Student;
import java.util.Optional;


@Repository
public interface StudentRepo
                extends JpaRepository<Student, Long> {

        Optional<Student> findById(
                        String studentId);
}

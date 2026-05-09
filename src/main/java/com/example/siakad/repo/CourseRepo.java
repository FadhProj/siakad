package com.example.siakad.repo;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.*;

import com.example.siakad.model.Course;

@Repository
public interface CourseRepo
        extends JpaRepository<Course, String> {
}

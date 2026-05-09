package com.example.siakad.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.*;

import com.example.siakad.model.ClassGroup;

@Repository
public interface ClassGroupRepo
        extends JpaRepository<ClassGroup, String> {

                Optional<ClassGroup> findById(
                        String classGroupId);
}

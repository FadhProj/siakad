package com.example.siakad.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.*;

import com.example.siakad.model.*;
import com.example.siakad.repo.*;

@Service
public class EnrollmentService {

    @Autowired
    private StudentRepo studentRepo;

    @Autowired
    private ClassGroupRepo classGroupRepo;

    @Autowired
    private EnrollmentRepo enrollmentRepo;

    @Autowired
    private StudyPlanCardRepo studyPlanCardRepo;

    public Enrollment enroll(
            String studentId,
            String classGroupId,
            String semester
    ) {

        Student student = studentRepo
                .findById(studentId)
                .orElseThrow();

        ClassGroup classGroup = classGroupRepo
                .findById(classGroupId)
                .orElseThrow();

        StudyPlanCard spk = studyPlanCardRepo
                .findByStudentIdAndSemester(
                        studentId,
                        semester
                )
                .orElseGet(() -> {

                    StudyPlanCard newSpk =
                            new StudyPlanCard();

                    newSpk.setSemester(semester);
                    newSpk.setStudent(student);

                    return studyPlanCardRepo
                            .save(newSpk);
                });

        Enrollment enrollment = new Enrollment();

        enrollment.setStudyPlanCard(spk);
        enrollment.setClassGroup(classGroup);
        enrollment.setStatus("ACTIVE");

        return enrollmentRepo.save(enrollment);
    }
}

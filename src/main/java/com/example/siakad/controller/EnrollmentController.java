package com.example.siakad.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.siakad.repo.ClassGroupRepo;
import com.example.siakad.repo.EnrollmentRepo;
import com.example.siakad.repo.StudentRepo;
import com.example.siakad.service.EnrollmentService;

@Controller
@RequestMapping("/enrollment")
public class EnrollmentController {

        @Autowired
        private EnrollmentService enrollmentService;

        @Autowired
        private StudentRepo studentRepo;

        @Autowired
        private EnrollmentRepo enrollmentRepo;

        @Autowired
        private ClassGroupRepo classGroupRepo;

        @GetMapping("/form")
        public String form(Model model) {

                model.addAttribute(
                                "students",
                                studentRepo.findAll());

                model.addAttribute(
                                "classGroups",
                                classGroupRepo.findAll());

                return "enrollment/form";
        }

        @PostMapping("/save")
        public String save(
                        @RequestParam String studentId,
                        @RequestParam String classGroupId,
                        @RequestParam String semester) {

                enrollmentService.enroll(
                                studentId,
                                classGroupId,
                                semester);

                return "redirect:/enrollment/list";
        }

        @GetMapping("/list")
        public String list(Model model) {

                model.addAttribute(
                                "enrollments",
                                enrollmentRepo.findAll());

                return "enrollment/list";
        }
}
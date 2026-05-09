package com.example.siakad.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentDashboardController {

    @GetMapping("/")
    public String dashboard() {
        return "dashboard";
    }
}
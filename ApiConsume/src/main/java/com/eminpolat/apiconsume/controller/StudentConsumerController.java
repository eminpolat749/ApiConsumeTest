package com.eminpolat.apiconsume.controller;

import com.eminpolat.apiconsume.dto.Student;
import com.eminpolat.apiconsume.service.StudentClientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentConsumerController {

    private final StudentClientService studentClientService;

    public StudentConsumerController(StudentClientService studentClientService) {
        this.studentClientService = studentClientService;
    }

    @GetMapping("/consume/students")
    public List<Student> consumeStudents() {
        studentClientService.authenticate();
        return studentClientService.getAllStudents();
    }
}
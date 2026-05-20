package com.rikkeiedu.student.controller;

import com.rikkeiedu.student.entity.Student;
import com.rikkeiedu.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    @Autowired
    private StudentRepository studentRepository;

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents(){
        List<Student> students = studentRepository.findAll();
        return ResponseEntity.ok(students);
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        student.setId(null);
        Student newStudent = studentRepository.save(student);
        return ResponseEntity.status(201).body(newStudent);
    }
}

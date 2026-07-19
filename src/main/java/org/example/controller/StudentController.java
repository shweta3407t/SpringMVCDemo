package org.example.controller;

import org.example.entity.Student;
import org.example.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    StudentService studentService;

    public StudentController(StudentService s) {
        this.studentService = s;
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        Student studentResp = studentService.createStudent(student);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(studentResp);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> readOneStudent(@PathVariable("id") Long id) {
        Student studentResp = studentService.readStudent(id);

        if (studentResp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentResp);
    }

    @GetMapping
    public ResponseEntity<List<Student>> readAllStudent() {
        List<Student> studentResp = studentService.readAllStudent();

        if (studentResp.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(studentResp);
    }
}


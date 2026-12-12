package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.Student;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private Map<Integer, Student> students = new HashMap<>();

    // 1. Add Student
    @PostMapping
    public ResponseEntity<Student> addStudent(
            @RequestBody Student student) {

        if (students.containsKey(student.getId())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        students.put(student.getId(), student);

        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    // 2. Get All Students
    @GetMapping
    public ResponseEntity<Map<Integer, Student>> getAllStudents() {

        return ResponseEntity.ok(students);
    }

    // 3. Get Student By ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(
            @PathVariable int id) {

        Student student = students.get(id);

        if (student == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(student);
    }

    // 4. Update Student
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable int id,
            @RequestBody Student updatedStudent) {

        if (!students.containsKey(id)) {
            return ResponseEntity.notFound().build();
        }

        if (updatedStudent.getId() != id) {
            return ResponseEntity.badRequest().build();
        }

        students.put(id, updatedStudent);

        return ResponseEntity.ok(updatedStudent);
    }

    // 5. Delete Student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable int id) {

        if (!students.containsKey(id)) {
            return ResponseEntity.notFound().build();
        }

        students.remove(id);

        return ResponseEntity.noContent().build();
    }
}

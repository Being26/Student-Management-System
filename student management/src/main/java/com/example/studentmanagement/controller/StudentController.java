package com.example.studentmanagement.controller;

import com.example.studentmanagement.dto.StudentRequest;
import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/students")
@Validated
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Add a new student
    @PostMapping
    public ResponseEntity<Student> createStudent(@Valid @RequestBody StudentRequest request) {
        Student s = new Student(request.getName(), request.getAge(), request.getEmail());
        Student created = studentService.createStudent(s);
        return ResponseEntity.created(URI.create("/students/" + created.getId())).body(created);
    }

    // Update student details
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @Valid @RequestBody StudentRequest request) {
        Student s = new Student(request.getName(), request.getAge(), request.getEmail());
        Student updated = studentService.updateStudent(id, s);
        return ResponseEntity.ok(updated);
    }

    // Delete a student
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    // Get all students (with pagination & sorting)
    @GetMapping
    public ResponseEntity<?> getAllStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,asc") String[] sort
    ) {
        Sort.Direction dir = sort[1].equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Sort sortOrder = Sort.by(dir, sort[0]);
        Pageable pageable = PageRequest.of(page, size, sortOrder);
        Page<Student> result = studentService.getAllStudents(pageable);
        return ResponseEntity.ok(result);
    }

    // Get student by id
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    // Assign course to student
    @PostMapping("/{id}/course/{courseId}")
    public ResponseEntity<Student> assignCourse(@PathVariable Long id, @PathVariable Long courseId) {
        Student updated = studentService.assignCourse(id, courseId);
        return ResponseEntity.ok(updated);
    }

    // Find students by course name
    @GetMapping("/by-course-name")
    public ResponseEntity<List<Student>> getByCourseName(@RequestParam String courseName) {
        return ResponseEntity.ok(studentService.findByCourseName(courseName));
    }
}

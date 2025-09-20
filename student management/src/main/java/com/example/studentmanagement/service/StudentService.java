package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StudentService {
    Student createStudent(Student student);
    Student updateStudent(Long id, Student student);
    void deleteStudent(Long id);
    List<Student> getAllStudents();
    Page<Student> getAllStudents(Pageable pageable);
    Student getStudentById(Long id);
    Student assignCourse(Long studentId, Long courseId);
    List<Student> findByCourseName(String courseName);
}

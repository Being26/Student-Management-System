package com.example.studentmanagement.service.impl;

import com.example.studentmanagement.entity.Course;
import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.exception.BadRequestException;
import com.example.studentmanagement.exception.ResourceNotFoundException;
import com.example.studentmanagement.repository.CourseRepository;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    @Transactional
    public Student createStudent(Student student) {
        if (student.getAge() == null || student.getAge() < 18) {
            throw new BadRequestException("Student age must be at least 18");
        }
        Optional.ofNullable(student.getEmail())
                .flatMap(studentRepository::findByEmail)
                .ifPresent(s -> { throw new BadRequestException("Email already exists"); });

        try {
            return studentRepository.save(student);
        } catch (DataIntegrityViolationException ex) {
            throw new DataIntegrityViolationException("Constraint violation: " + ex.getRootCause().getMessage());
        }
    }

    @Override
    @Transactional
    public Student updateStudent(Long id, Student student) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));

        if (student.getAge() != null && student.getAge() < 18) {
            throw new BadRequestException("Student age must be at least 18");
        }

        // if email is updated, check uniqueness
        if (student.getEmail() != null && !student.getEmail().equals(existing.getEmail())) {
            studentRepository.findByEmail(student.getEmail()).ifPresent(s -> {
                throw new BadRequestException("Email already exists");
            });
            existing.setEmail(student.getEmail());
        }

        if (student.getName() != null) existing.setName(student.getName());
        if (student.getAge() != null) existing.setAge(student.getAge());

        return studentRepository.save(existing);
    }

    @Override
    public void deleteStudent(Long id) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        studentRepository.delete(existing);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Page<Student> getAllStudents(Pageable pageable) {
        return studentRepository.findAll(pageable);
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    @Override
    @Transactional
    public Student assignCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + courseId));
        student.setCourse(course);
        return studentRepository.save(student);
    }

    @Override
    public List<Student> findByCourseName(String courseName) {
        return studentRepository.findByCourseName(courseName);
    }
}

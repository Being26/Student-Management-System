package com.example.studentmanagement.repository;

import com.example.studentmanagement.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);

    // JPQL custom query to find students by course name
    @Query("SELECT s FROM Student s WHERE s.course.name = :courseName")
    List<Student> findByCourseName(@Param("courseName") String courseName);

    // also support pageable
    @Query("SELECT s FROM Student s WHERE s.course.name = :courseName")
    Page<Student> findByCourseName(@Param("courseName") String courseName, Pageable pageable);
}

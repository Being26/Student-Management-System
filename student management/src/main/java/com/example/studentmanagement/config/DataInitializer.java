package com.example.studentmanagement.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.example.studentmanagement.entity.Course;
import com.example.studentmanagement.repository.CourseRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CourseRepository courseRepository;

    public DataInitializer(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (courseRepository.count() == 0) {
            courseRepository.save(new Course("Java Fundamentals", 3, 15000.0));
            courseRepository.save(new Course("Spring Boot Advanced", 4, 25000.0));
            courseRepository.save(new Course("Web Development", 6, 20000.0));
            System.out.println("Sample courses inserted.");
        }
    }
}

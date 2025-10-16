package com.elearning1.elearning_backend1.repository;

import com.elearning1.elearning_backend1.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    // Provides basic database CRUD operations for the Course entity
}

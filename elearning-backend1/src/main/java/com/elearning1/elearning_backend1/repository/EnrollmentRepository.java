package com.elearning1.elearning_backend1.repository;

import com.elearning1.elearning_backend1.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// No need to write any implementation! Spring handles this.
@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

}
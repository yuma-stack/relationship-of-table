package com.iteyuma.relationshipofentity.repository;

import com.iteyuma.relationshipofentity.domain.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer> {
}

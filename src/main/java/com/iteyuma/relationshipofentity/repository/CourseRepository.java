package com.iteyuma.relationshipofentity.repository;

import com.iteyuma.relationshipofentity.domain.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Integer> {
}

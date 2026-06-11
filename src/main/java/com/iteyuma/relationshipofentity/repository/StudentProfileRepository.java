package com.iteyuma.relationshipofentity.repository;

import com.iteyuma.relationshipofentity.domain.StudentProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentProfileRepository extends JpaRepository<StudentProfile, String> {
}

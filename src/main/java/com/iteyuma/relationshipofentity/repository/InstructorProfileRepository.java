package com.iteyuma.relationshipofentity.repository;

import com.iteyuma.relationshipofentity.domain.InstructorProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstructorProfileRepository extends JpaRepository<InstructorProfile, String> {
}

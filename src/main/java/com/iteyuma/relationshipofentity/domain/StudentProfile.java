package com.iteyuma.relationshipofentity.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "student_profiles")
public class StudentProfile {
    @Id
    private String userId;
    private String biography;
    private String facebookLink;
    private String githubLink;
    private String major;
    private String phoneNumber;
    private String university;

    @OneToMany(mappedBy = "studentProfile")
    private List<Enrollment> enrollments;
}

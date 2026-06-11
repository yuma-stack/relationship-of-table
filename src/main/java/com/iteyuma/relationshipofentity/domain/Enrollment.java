package com.iteyuma.relationshipofentity.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;



@Setter
@Getter
@Entity
@Table(name = "enrollments")
public class Enrollment {
    @Id
    private Integer id;
    private LocalDateTime enrolledAt;
    private LocalDateTime paymentAt;
    private String paymentMethod;
    private Boolean paymentStatus;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private StudentProfile studentProfile;

}

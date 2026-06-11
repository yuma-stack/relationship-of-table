package com.iteyuma.relationshipofentity.repository;

import com.iteyuma.relationshipofentity.domain.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Integer> {
}

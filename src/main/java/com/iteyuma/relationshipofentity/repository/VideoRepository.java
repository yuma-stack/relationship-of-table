package com.iteyuma.relationshipofentity.repository;

import com.iteyuma.relationshipofentity.domain.Video;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideoRepository extends JpaRepository<Video, Integer> {
}

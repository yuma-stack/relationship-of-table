package com.iteyuma.relationshipofentity.repository;

import com.iteyuma.relationshipofentity.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}

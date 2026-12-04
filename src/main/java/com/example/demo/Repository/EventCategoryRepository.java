package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.EventCategory;

public interface EventCategoryRepository extends JpaRepository<EventCategory , Long> {
    
}

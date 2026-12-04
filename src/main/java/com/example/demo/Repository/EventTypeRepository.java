package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.EventType;

public interface EventTypeRepository extends JpaRepository<EventType,Long> {
    
}

package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.EventPackage;

public interface EventPackageRepository extends JpaRepository<EventPackage,Long> {
    
}

package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.EventCategory;
import com.example.demo.service.EventCategoryService;

@RestController
@RequestMapping("/api/categories")
public class EventCategoryController {

    private final EventCategoryService eventCategoryService;

    public EventCategoryController(EventCategoryService eventCategoryService) {
        this.eventCategoryService = eventCategoryService;
    }

    @GetMapping
    public List<EventCategory> getAllCategories() {
        return eventCategoryService.getAllCategories();
    }

    @PostMapping
    public EventCategory createCategory(@RequestBody EventCategory category) {
        return eventCategoryService.createCategory(category);
    }
}
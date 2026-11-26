package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Event;
import com.example.demo.Repository.EventRepository;

@Service
public class EventService {

    private final EventRepository EventRepository;

    public EventService(EventRepository eventRepository) {
        this.EventRepository = eventRepository;
    }

    public List<Event> getAllEvents() {
    return EventRepository.findAll();
    }

}
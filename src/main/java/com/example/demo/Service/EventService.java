package com.example.demo.service;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Event;
import com.example.demo.exception.EventNotFoundException;
import com.example.demo.repository.EventRepository;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    public Event getEventById(Long id) {
        Optional <Event> event = eventRepository.findById(id);
            if(event.isPresent()) {
                return event.get();
            }else {
                throw new EventNotFoundException("Event Id not Found : " + id );
            }
    }

    public Event updateEvent(Long id, Event updatedEvent){
        Event existingEvent = getEventById(id);

        existingEvent.setName(updatedEvent.getName());
        existingEvent.setDescription(updatedEvent.getDescription());
        existingEvent.setLocation(updatedEvent.getLocation());
        existingEvent.setEventDate(updatedEvent.getEventDate());
        existingEvent.setTicketPrice(updatedEvent.getTicketPrice());
        existingEvent.setAvailableSeats(updatedEvent.getAvailableSeats());

        return eventRepository.save(existingEvent);
    }

        public void deleteEvent(Long id)
            {
                Event existingEvent = getEventById(id);
                eventRepository.delete(existingEvent);
            }  
  }


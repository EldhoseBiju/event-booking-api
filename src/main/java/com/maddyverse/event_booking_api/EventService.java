package com.maddyverse.event_booking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EventService {
    
    @Autowired
    private EventRepository eventRepository;
    
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }
    
    public String bookTickets(Long eventId, Integer quantity) {
        Optional<Event> eventOpt = eventRepository.findById(eventId);
        
        if (!eventOpt.isPresent()) {
            return "Event not found";
        }
        
        Event event = eventOpt.get();
        
        if (event.getAvailableSlots() < quantity) {
            return "Only " + event.getAvailableSlots() + " tickets available, but you asked for " + quantity + "!";
        }
        
        event.setAvailableSlots(event.getAvailableSlots() - quantity);
        eventRepository.save(event);
        
        return "🎉 Booked " + quantity + " tickets!";
    }
    
    public Integer getRemainingSlots(Long eventId) {
        Optional<Event> eventOpt = eventRepository.findById(eventId);
        return eventOpt.isPresent() ? eventOpt.get().getAvailableSlots() : 0;
    }
}

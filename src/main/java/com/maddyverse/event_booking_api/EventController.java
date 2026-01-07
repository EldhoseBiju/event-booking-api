package com.maddyverse.event_booking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api")
public class EventController {
    
    @Autowired
    private EventService eventService;
    
    @GetMapping("/events")
    public ResponseEntity<Map<String, Object>> getAllEvents() {
        List<Event> events = eventService.getAllEvents();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("events", events);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/events/{id}/book")
    public ResponseEntity<Map<String, Object>> bookTickets(@PathVariable Long id, @RequestBody Map<String, Integer> request) {
        Integer quantity = request.get("quantity");
        String message = eventService.bookTickets(id, quantity);
        
        Map<String, Object> response = new HashMap<>();
        
        if (message.contains("🎉")) {
            response.put("success", true);
            response.put("message", message);
            response.put("remaining_slots", eventService.getRemainingSlots(id));
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", message);
            return ResponseEntity.badRequest().body(response);
        }
    }
}

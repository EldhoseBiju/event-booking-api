package com.maddyverse.event_booking_api;

import jakarta.persistence.*;

@Entity
@Table(name = "events")
public class Event {
    @Id
    private Long id;
    
    private String name;
    
    @Column(name = "available_slots")
    private Integer availableSlots;
    
    public Event() {}
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public Integer getAvailableSlots() { return availableSlots; }
    public void setAvailableSlots(Integer availableSlots) { this.availableSlots = availableSlots; }
}

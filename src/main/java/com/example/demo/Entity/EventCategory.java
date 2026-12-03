package com.example.demo.entity;
 
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="event_categories")

public class EventCategory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long Id;
    private String name;
    
    public EventCategory() {
    }

     public EventCategory(String name) {
        this.name = name;
    }

    public Long getid(Long id){
        return id;
    }

    public String getName(String name){
        return name;
    }
    
    public void setName(String name){
        this.name = name;
    }
}

package com.example.demo.entity;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "event_type_id")
    private EventType eventType;

    @ManyToOne
    @JoinColumn(name = "package_id")
    private EventPackage eventPackage;

    private LocalDate eventDate;

    private LocalTime startTime;

    private LocalTime endTime;

    private String location;

    private Integer guestCount;

    private String specialRequirements;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    public Booking() {
    }

   
public Long getId() {
    return id;
}

public Customer getCustomer() {
    return customer;
}

public void setCustomer(Customer customer) {
    this.customer = customer;
}

public EventType getEventType() {
    return eventType;
}

public void setEventType(EventType eventType) {
    this.eventType = eventType;
}

public EventPackage getEventPackage() {
    return eventPackage;
}

public void setEventPackage(EventPackage eventPackage) {
    this.eventPackage = eventPackage;
}

public LocalDate getEventDate() {
    return eventDate;
}

public void setEventDate(LocalDate eventDate) {
    this.eventDate = eventDate;
}

public LocalTime getStartTime() {
    return startTime;
}

public void setStartTime(LocalTime startTime) {
    this.startTime = startTime;
}

public LocalTime getEndTime() {
    return endTime;
}

public void setEndTime(LocalTime endTime) {
    this.endTime = endTime;
}

public String getLocation() {
    return location;
}

public void setLocation(String location) {
    this.location = location;
}

public Integer getGuestCount() {
    return guestCount;
}

public void setGuestCount(Integer guestCount) {
    this.guestCount = guestCount;
}

public String getSpecialRequirements() {
    return specialRequirements;
}

public void setSpecialRequirements(String specialRequirements) {
    this.specialRequirements = specialRequirements;
}

public BookingStatus getStatus() {
    return status;
}

public void setStatus(BookingStatus status) {
    this.status = status;
}

}

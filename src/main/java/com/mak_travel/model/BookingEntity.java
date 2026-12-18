package com.mak_travel.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

@Entity
@Table(name = "bookings")
public class BookingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "booking_ref", nullable = false, unique = true, length = 32)
    private String bookingRef;

    @Column(nullable = false, length = 24)
    private String status;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, length = 120)
    private String carrier;

    @Column(nullable = false)
    private Double fare;

    @Column(nullable = false, length = 16)
    private String currency;

    @Column(name = "passenger_name", nullable = false, length = 120)
    private String passengerName;

    @Column(name = "passenger_email", nullable = false, length = 150)
    private String passengerEmail;

    @Column(name = "passenger_phone", nullable = false, length = 40)
    private String passengerPhone;

    @Column(name = "travel_date", length = 32)
    private String date;

    @Column(name = "return_date", length = 32)
    private String returnDate;

    @Column(nullable = false)
    private Integer passengers;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    public void onCreate() {
        if (this.createdAt == null) {
            this.createdAt = Instant.now();
        }
        if (this.status == null || this.status.isBlank()) {
            this.status = "CONFIRMED";
        }
    }

    public Map<String, Object> toResponseMap() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", id);
        map.put("bookingRef", bookingRef);
        map.put("status", status);
        map.put("title", title);
        map.put("carrier", carrier);
        map.put("fare", fare);
        map.put("currency", currency);
        map.put("passengerName", passengerName);
        map.put("passengerEmail", passengerEmail);
        map.put("passengerPhone", passengerPhone);
        map.put("date", date);
        map.put("returnDate", returnDate);
        map.put("passengers", passengers);
        map.put("createdAt", createdAt != null ? createdAt.toString() : null);
        return map;
    }

    public Long getId() { return id; }
    public String getBookingRef() { return bookingRef; }
    public void setBookingRef(String bookingRef) { this.bookingRef = bookingRef; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCarrier() { return carrier; }
    public void setCarrier(String carrier) { this.carrier = carrier; }
    public Double getFare() { return fare; }
    public void setFare(Double fare) { this.fare = fare; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }
    public String getPassengerEmail() { return passengerEmail; }
    public void setPassengerEmail(String passengerEmail) { this.passengerEmail = passengerEmail; }
    public String getPassengerPhone() { return passengerPhone; }
    public void setPassengerPhone(String passengerPhone) { this.passengerPhone = passengerPhone; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getReturnDate() { return returnDate; }
    public void setReturnDate(String returnDate) { this.returnDate = returnDate; }
    public Integer getPassengers() { return passengers; }
    public void setPassengers(Integer passengers) { this.passengers = passengers; }
    public Instant getCreatedAt() { return createdAt; }
}

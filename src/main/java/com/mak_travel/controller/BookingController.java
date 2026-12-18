package com.mak_travel.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class BookingController {

    private final ConcurrentLinkedQueue> bookings = new ConcurrentLinkedQueue<>();

    @PostMapping("/bookings")
    public Map<String, Object> createBooking(@RequestBody Map<String, Object> payload) {
        String bookingRef = "MFT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Map<String, Object> record = new LinkedHashMap<>();
        record.put("bookingRef", bookingRef);
        record.put("status", "CONFIRMED");
        record.put("title", String.valueOf(payload.getOrDefault("title", "Trip Booking")));
        record.put("carrier", String.valueOf(payload.getOrDefault("carrier", "MakFlyTravel Partner")));
        record.put("fare", payload.getOrDefault("fare", 0));
        record.put("currency", String.valueOf(payload.getOrDefault("currency", "BDT")));
        record.put("passengerName", String.valueOf(payload.getOrDefault("passengerName", "")));
        record.put("passengerEmail", String.valueOf(payload.getOrDefault("passengerEmail", "")));
        record.put("passengerPhone", String.valueOf(payload.getOrDefault("passengerPhone", "")));
        record.put("date", String.valueOf(payload.getOrDefault("date", "")));
        record.put("returnDate", String.valueOf(payload.getOrDefault("returnDate", "")));
        record.put("passengers", payload.getOrDefault("passengers", 1));

        bookings.add(record);
        return record;
    }

    @GetMapping("/bookings")
    public Map<String, Object> listBookings() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("count", bookings.size());
        response.put("bookings", bookings.toArray());
        return response;
    }
}

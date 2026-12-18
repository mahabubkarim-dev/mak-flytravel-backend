package com.mak_travel.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class BookingController {

    private final AtomicInteger seq = new AtomicInteger(0);
    private final ConcurrentHashMap<Integer, Map<String, Object>> store = new ConcurrentHashMap<>();

    @PostMapping("/bookings")
    public ResponseEntity> createBooking(@RequestBody Map<String, Object> payload) {
        Map<String, Object> safePayload = payload != null ? payload : new LinkedHashMap<>();

        int id = seq.incrementAndGet();
        String bookingRef = "MFT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Map<String, Object> record = new LinkedHashMap<>();
        record.put("id", id);
        record.put("bookingRef", bookingRef);
        record.put("status", "CONFIRMED");
        record.put("title", String.valueOf(safePayload.getOrDefault("title", "Trip Booking")));
        record.put("carrier", String.valueOf(safePayload.getOrDefault("carrier", "MakFlyTravel Partner")));
        record.put("fare", safePayload.getOrDefault("fare", 0));
        record.put("currency", String.valueOf(safePayload.getOrDefault("currency", "BDT")));
        record.put("passengerName", String.valueOf(safePayload.getOrDefault("passengerName", "")));
        record.put("passengerEmail", String.valueOf(safePayload.getOrDefault("passengerEmail", "")));
        record.put("passengerPhone", String.valueOf(safePayload.getOrDefault("passengerPhone", "")));
        record.put("date", String.valueOf(safePayload.getOrDefault("date", "")));
        record.put("returnDate", String.valueOf(safePayload.getOrDefault("returnDate", "")));
        record.put("passengers", safePayload.getOrDefault("passengers", 1));

        store.put(id, record);
        return ResponseEntity.status(HttpStatus.CREATED).body(record);
    }

    @GetMapping("/bookings")
    public Map<String, Object> listBookings() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("count", store.size());
        response.put("bookings", store.values());
        return response;
    }
}

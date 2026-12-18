package com.mak_travel.controller;

import com.mak_travel.model.BookingEntity;
import com.mak_travel.repository.BookingRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class BookingController {

    private final BookingRepository bookingRepository;

    public BookingController(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @PostMapping("/bookings")
    public ResponseEntity> createBooking(@RequestBody Map<String, Object> payload) {
        Map<String, Object> safePayload = payload != null ? payload : new LinkedHashMap<>();

        BookingEntity entity = new BookingEntity();
        entity.setBookingRef("MFT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        entity.setStatus("CONFIRMED");
        entity.setTitle(String.valueOf(safePayload.getOrDefault("title", "Trip Booking")));
        entity.setCarrier(String.valueOf(safePayload.getOrDefault("carrier", "MakFlyTravel Partner")));
        entity.setFare(parseDouble(safePayload.getOrDefault("fare", 0)));
        entity.setCurrency(String.valueOf(safePayload.getOrDefault("currency", "BDT")));
        entity.setPassengerName(String.valueOf(safePayload.getOrDefault("passengerName", "")));
        entity.setPassengerEmail(String.valueOf(safePayload.getOrDefault("passengerEmail", "")));
        entity.setPassengerPhone(String.valueOf(safePayload.getOrDefault("passengerPhone", "")));
        entity.setDate(String.valueOf(safePayload.getOrDefault("date", "")));
        entity.setReturnDate(String.valueOf(safePayload.getOrDefault("returnDate", "")));
        entity.setPassengers(parseInt(safePayload.getOrDefault("passengers", 1)));

        BookingEntity saved = bookingRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved.toResponseMap());
    }

    @GetMapping("/bookings")
    public Map<String, Object> listBookings() {
        List<BookingEntity> entities = bookingRepository.findAllByOrderByIdDesc();
        List> rows = new ArrayList<>(entities.size());
        for (BookingEntity entity : entities) {
            rows.add(entity.toResponseMap());
        }

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("count", rows.size());
        response.put("bookings", rows);
        return response;
    }

    @GetMapping("/bookings/{bookingRef}")
    public ResponseEntity> getBookingByRef(@PathVariable String bookingRef) {
        return bookingRepository.findByBookingRef(bookingRef)
                .map(entity -> ResponseEntity.ok(entity.toResponseMap()))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Booking not found", "bookingRef", bookingRef)));
    }

    private Double parseDouble(Object value) {
        if (value instanceof Number num) {
            return num.doubleValue();
        }
        try {
            return Double.parseDouble(String.valueOf(value));
        } catch (Exception ex) {
            return 0.0;
        }
    }

    private Integer parseInt(Object value) {
        if (value instanceof Number num) {
            return num.intValue();
        }
        try {
            return Integer.parseInt(String.valueOf(value));
        } catch (Exception ex) {
            return 1;
        }
    }
}

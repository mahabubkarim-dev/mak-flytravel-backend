package com.mak__flytravel.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class BookingHistoryService {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public BookingHistoryService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List getAllBookings() {
        return jdbcTemplate.queryForList("SELECT * FROM bookings ORDER BY id DESC");
    }

    public List getBookingsByUserEmail(String email) {
        return jdbcTemplate.queryForList("SELECT * FROM bookings WHERE user_email = ? ORDER BY id DESC", email);
    }

    public Map getBookingById(Long id) {
        List rows = jdbcTemplate.queryForList("SELECT * FROM bookings WHERE id = ?", id);
        return rows.isEmpty() ? null : (Map) rows.get(0);
    }

    public int createBooking(String userEmail, String passengerName, String routeFrom,
                            String routeTo, String travelDate, String status, double amount) {
        String sql = "INSERT INTO bookings (user_email, passenger_name, route_from, route_to, travel_date, status, amount) VALUES (?, ?, ?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql, userEmail, passengerName, routeFrom, routeTo, travelDate, status, amount);
    }

    public int updateBookingStatus(Long id, String status) {
        return jdbcTemplate.update("UPDATE bookings SET status = ? WHERE id = ?", status, id);
    }

    public int deleteBooking(Long id) {
        return jdbcTemplate.update("DELETE FROM bookings WHERE id = ?", id);
    }
}

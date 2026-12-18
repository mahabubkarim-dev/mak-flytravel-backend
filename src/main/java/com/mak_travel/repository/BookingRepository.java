package com.mak_travel.repository;

import com.mak_travel.model.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<BookingEntity, Long> {
    Optional<BookingEntity> findByBookingRef(String bookingRef);
    List<BookingEntity> findAllByOrderByIdDesc();
}

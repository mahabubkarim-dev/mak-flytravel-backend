package com.mak_flytravel.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "booking_voids")
public class BookingVoid {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "void_code", nullable = false, unique = true)
    private String voidCode;

    @Column(name = "booking_id", nullable = false)
    private Long bookingId;

    @Column(name = "void_fee", nullable = false)
    private BigDecimal voidFee = BigDecimal.ZERO;

    private String reason;

    @Column(nullable = false)
    private String status = "REQUESTED";

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getVoidCode() { return voidCode; }
    public void setVoidCode(String voidCode) { this.voidCode = voidCode; }
    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
    public BigDecimal getVoidFee() { return voidFee; }
    public void setVoidFee(BigDecimal voidFee) { this.voidFee = voidFee; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
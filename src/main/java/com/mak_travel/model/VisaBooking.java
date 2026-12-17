package com.mak_flytravel.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "visa_bookings")
public class VisaBooking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "booking_id", nullable = false)
    private Long bookingId;

    @Column(name = "visa_application_id", nullable = false)
    private Long visaApplicationId;

    @Column(name = "visa_fee", nullable = false)
    private BigDecimal visaFee = BigDecimal.ZERO;

    @Column(name = "service_charge", nullable = false)
    private BigDecimal serviceCharge = BigDecimal.ZERO;

    @Column(nullable = false)
    private String status = "PROCESSING";

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
    public Long getVisaApplicationId() { return visaApplicationId; }
    public void setVisaApplicationId(Long visaApplicationId) { this.visaApplicationId = visaApplicationId; }
    public BigDecimal getVisaFee() { return visaFee; }
    public void setVisaFee(BigDecimal visaFee) { this.visaFee = visaFee; }
    public BigDecimal getServiceCharge() { return serviceCharge; }
    public void setServiceCharge(BigDecimal serviceCharge) { this.serviceCharge = serviceCharge; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
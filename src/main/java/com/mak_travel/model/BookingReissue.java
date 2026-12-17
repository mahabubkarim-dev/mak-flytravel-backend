package com.mak_flytravel.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "booking_reissues")
public class BookingReissue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "reissue_code", nullable = false, unique = true)
    private String reissueCode;

    @Column(name = "booking_id", nullable = false)
    private Long bookingId;

    @Column(name = "new_travel_date")
    private LocalDateTime newTravelDate;

    @Column(name = "penalty_amount", nullable = false)
    private BigDecimal penaltyAmount = BigDecimal.ZERO;

    @Column(name = "fare_difference", nullable = false)
    private BigDecimal fareDifference = BigDecimal.ZERO;

    @Column(nullable = false)
    private String status = "PENDING";

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getReissueCode() { return reissueCode; }
    public void setReissueCode(String reissueCode) { this.reissueCode = reissueCode; }
    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
    public LocalDateTime getNewTravelDate() { return newTravelDate; }
    public void setNewTravelDate(LocalDateTime newTravelDate) { this.newTravelDate = newTravelDate; }
    public BigDecimal getPenaltyAmount() { return penaltyAmount; }
    public void setPenaltyAmount(BigDecimal penaltyAmount) { this.penaltyAmount = penaltyAmount; }
    public BigDecimal getFareDifference() { return fareDifference; }
    public void setFareDifference(BigDecimal fareDifference) { this.fareDifference = fareDifference; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
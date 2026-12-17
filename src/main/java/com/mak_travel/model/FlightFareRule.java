package com.mak_flytravel.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "flight_fare_rules")
public class FlightFareRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "flight_id", nullable = false)
    private Long flightId;

    @Column(name = "fare_basis_code")
    private String fareBasisCode;

    @Column(name = "is_refundable", nullable = false)
    private Boolean isRefundable = false;

    @Column(name = "refund_penalty", nullable = false)
    private BigDecimal refundPenalty = BigDecimal.ZERO;

    @Column(name = "change_penalty", nullable = false)
    private BigDecimal changePenalty = BigDecimal.ZERO;

    @Column(columnDefinition = "TEXT")
    private String terms;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getFlightId() { return flightId; }
    public void setFlightId(Long flightId) { this.flightId = flightId; }
    public String getFareBasisCode() { return fareBasisCode; }
    public void setFareBasisCode(String fareBasisCode) { this.fareBasisCode = fareBasisCode; }
    public Boolean getIsRefundable() { return isRefundable; }
    public void setIsRefundable(Boolean isRefundable) { this.isRefundable = isRefundable; }
    public BigDecimal getRefundPenalty() { return refundPenalty; }
    public void setRefundPenalty(BigDecimal refundPenalty) { this.refundPenalty = refundPenalty; }
    public BigDecimal getChangePenalty() { return changePenalty; }
    public void setChangePenalty(BigDecimal changePenalty) { this.changePenalty = changePenalty; }
    public String getTerms() { return terms; }
    public void setTerms(String terms) { this.terms = terms; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
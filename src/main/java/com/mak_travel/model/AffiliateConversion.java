package com.mak_flytravel.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "affiliate_conversions")
public class AffiliateConversion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "affiliate_partner_id", nullable = false)
    private Long affiliatePartnerId;

    @Column(name = "click_id")
    private Long clickId;

    @Column(name = "booking_id", nullable = false)
    private Long bookingId;

    @Column(name = "commission_amount", nullable = false)
    private BigDecimal commissionAmount = BigDecimal.ZERO;

    @Column(nullable = false)
    private String status = "PENDING";

    @Column(name = "converted_at", insertable = false, updatable = false)
    private LocalDateTime convertedAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getAffiliatePartnerId() { return affiliatePartnerId; }
    public void setAffiliatePartnerId(Long affiliatePartnerId) { this.affiliatePartnerId = affiliatePartnerId; }
    public Long getClickId() { return clickId; }
    public void setClickId(Long clickId) { this.clickId = clickId; }
    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
    public BigDecimal getCommissionAmount() { return commissionAmount; }
    public void setCommissionAmount(BigDecimal commissionAmount) { this.commissionAmount = commissionAmount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getConvertedAt() { return convertedAt; }
}
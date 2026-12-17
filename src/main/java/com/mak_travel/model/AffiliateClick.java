package com.mak_flytravel.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "affiliate_clicks")
public class AffiliateClick {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "affiliate_partner_id", nullable = false)
    private Long affiliatePartnerId;

    @Column(name = "tracking_code")
    private String trackingCode;

    @Column(name = "landing_url")
    private String landingUrl;

    @Column(name = "ip_address")
    private String ipAddress;

    @Column(name = "clicked_at", insertable = false, updatable = false)
    private LocalDateTime clickedAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getAffiliatePartnerId() { return affiliatePartnerId; }
    public void setAffiliatePartnerId(Long affiliatePartnerId) { this.affiliatePartnerId = affiliatePartnerId; }
    public String getTrackingCode() { return trackingCode; }
    public void setTrackingCode(String trackingCode) { this.trackingCode = trackingCode; }
    public String getLandingUrl() { return landingUrl; }
    public void setLandingUrl(String landingUrl) { this.landingUrl = landingUrl; }
    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
    public LocalDateTime getClickedAt() { return clickedAt; }
}
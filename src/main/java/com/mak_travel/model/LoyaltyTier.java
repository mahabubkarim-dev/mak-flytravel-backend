package com.mak_flytravel.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "loyalty_tiers")
public class LoyaltyTier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tier_name", nullable = false, unique = true)
    private String tierName;

    @Column(name = "min_points", nullable = false)
    private Long minPoints = 0L;

    @Column(name = "bonus_multiplier", nullable = false)
    private BigDecimal bonusMultiplier = BigDecimal.ONE;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTierName() { return tierName; }
    public void setTierName(String tierName) { this.tierName = tierName; }
    public Long getMinPoints() { return minPoints; }
    public void setMinPoints(Long minPoints) { this.minPoints = minPoints; }
    public BigDecimal getBonusMultiplier() { return bonusMultiplier; }
    public void setBonusMultiplier(BigDecimal bonusMultiplier) { this.bonusMultiplier = bonusMultiplier; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
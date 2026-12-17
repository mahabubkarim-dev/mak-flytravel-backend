package com.mak_flytravel.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "referral_rewards")
public class ReferralReward {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "referral_code_id", nullable = false)
    private Long referralCodeId;

    @Column(name = "referred_customer_id")
    private Long referredCustomerId;

    @Column(name = "reward_amount", nullable = false)
    private BigDecimal rewardAmount = BigDecimal.ZERO;

    @Column(nullable = false)
    private String status = "PENDING";

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getReferralCodeId() { return referralCodeId; }
    public void setReferralCodeId(Long referralCodeId) { this.referralCodeId = referralCodeId; }
    public Long getReferredCustomerId() { return referredCustomerId; }
    public void setReferredCustomerId(Long referredCustomerId) { this.referredCustomerId = referredCustomerId; }
    public BigDecimal getRewardAmount() { return rewardAmount; }
    public void setRewardAmount(BigDecimal rewardAmount) { this.rewardAmount = rewardAmount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
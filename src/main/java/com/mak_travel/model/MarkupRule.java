package com.mak_flytravel.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "markup_rules")
public class MarkupRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rule_code", nullable = false, unique = true)
    private String ruleCode;

    @Column(name = "service_type", nullable = false)
    private String serviceType = "FLIGHT";

    @Column(name = "markup_type", nullable = false)
    private String markupType = "FIXED";

    @Column(name = "markup_value", nullable = false)
    private BigDecimal markupValue = BigDecimal.ZERO;

    @Column(nullable = false)
    private String status = "ACTIVE";

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRuleCode() { return ruleCode; }
    public void setRuleCode(String ruleCode) { this.ruleCode = ruleCode; }
    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }
    public String getMarkupType() { return markupType; }
    public void setMarkupType(String markupType) { this.markupType = markupType; }
    public BigDecimal getMarkupValue() { return markupValue; }
    public void setMarkupValue(BigDecimal markupValue) { this.markupValue = markupValue; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
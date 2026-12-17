package com.mak_flytravel.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "flash_sale_items")
public class FlashSaleItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "flash_sale_id", nullable = false)
    private Long flashSaleId;

    @Column(name = "service_type", nullable = false)
    private String serviceType;

    @Column(name = "reference_id", nullable = false)
    private Long referenceId;

    @Column(name = "discount_percent", nullable = false)
    private BigDecimal discountPercent = BigDecimal.ZERO;

    @Column(name = "stock_limit", nullable = false)
    private Integer stockLimit = 0;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getFlashSaleId() { return flashSaleId; }
    public void setFlashSaleId(Long flashSaleId) { this.flashSaleId = flashSaleId; }
    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }
    public Long getReferenceId() { return referenceId; }
    public void setReferenceId(Long referenceId) { this.referenceId = referenceId; }
    public BigDecimal getDiscountPercent() { return discountPercent; }
    public void setDiscountPercent(BigDecimal discountPercent) { this.discountPercent = discountPercent; }
    public Integer getStockLimit() { return stockLimit; }
    public void setStockLimit(Integer stockLimit) { this.stockLimit = stockLimit; }
}
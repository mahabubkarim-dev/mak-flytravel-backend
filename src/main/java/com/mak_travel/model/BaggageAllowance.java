package com.mak_flytravel.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "baggage_allowances")
public class BaggageAllowance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "airline_id", nullable = false)
    private Long airlineId;

    @Column(name = "cabin_class", nullable = false)
    private String cabinClass = "ECONOMY";

    @Column(name = "checkin_weight_kg", nullable = false)
    private Integer checkinWeightKg = 20;

    @Column(name = "cabin_weight_kg", nullable = false)
    private Integer cabinWeightKg = 7;

    @Column(name = "extra_bag_fee", nullable = false)
    private BigDecimal extraBagFee = BigDecimal.ZERO;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getAirlineId() { return airlineId; }
    public void setAirlineId(Long airlineId) { this.airlineId = airlineId; }
    public String getCabinClass() { return cabinClass; }
    public void setCabinClass(String cabinClass) { this.cabinClass = cabinClass; }
    public Integer getCheckinWeightKg() { return checkinWeightKg; }
    public void setCheckinWeightKg(Integer checkinWeightKg) { this.checkinWeightKg = checkinWeightKg; }
    public Integer getCabinWeightKg() { return cabinWeightKg; }
    public void setCabinWeightKg(Integer cabinWeightKg) { this.cabinWeightKg = cabinWeightKg; }
    public BigDecimal getExtraBagFee() { return extraBagFee; }
    public void setExtraBagFee(BigDecimal extraBagFee) { this.extraBagFee = extraBagFee; }
}
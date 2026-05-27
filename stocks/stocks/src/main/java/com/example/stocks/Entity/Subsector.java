package com.example.stocks.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "subsector_lookup", schema = "endeavour")
public class Subsector {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "subsector_id", nullable = false)
    private Integer subsectorId;

    @Column(name = "subsector_name", length = 75)
    private String subsectorName;

    @Column(name = "sector_id")
    private Integer sectorId;


    public Subsector() {
    }

    // --- Getters and Setters ---

    public Integer getSubsectorId() {
        return subsectorId;
    }

    public void setSubsectorId(Integer subsectorId) {
        this.subsectorId = subsectorId;
    }

    public String getSubsectorName() {
        return subsectorName;
    }

    public void setSubsectorName(String subsectorName) {
        this.subsectorName = subsectorName;
    }

    public Integer getSectorId() {
        return sectorId;
    }

    public void setSectorId(Integer sectorId) {
        this.sectorId = sectorId;
    }
}

package com.example.ErpPractice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "colour_master")
public class ColourMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "colour_id")
    private Integer colourId;

    @Column(name = "colour_name", length = 100, nullable = false)
    private String colourName;

    @Column(name = "is_active", columnDefinition = "bit(1)")
    private Boolean isActive;

    // Getters and Setters
    public Integer getColourId() {
        return colourId;
    }

    public void setColourId(Integer colourId) {
        this.colourId = colourId;
    }

    public String getColourName() {
        return colourName;
    }

    public void setColourName(String colourName) {
        this.colourName = colourName;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}

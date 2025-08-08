package com.example.ErpPractice.entity;



import jakarta.persistence.*;

@Entity
@Table(name = "manufacturer_master")
public class ManufacturerMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "manufacturer_id")
    private Integer manufacturerId;

    @Column(name = "manufacturer_name", length = 100, nullable = false)
    private String manufacturerName;

    @Column(name = "is_active", columnDefinition = "bit(1)")
    private Boolean isActive;

    // Getters and Setters
    public Integer getManufacturerId() {
        return manufacturerId;
    }

    public void setManufacturerId(Integer manufacturerId) {
        this.manufacturerId = manufacturerId;
    }

    public String getManufacturerName() {
        return manufacturerName;
    }

    public void setManufacturerName(String manufacturerName) {
        this.manufacturerName = manufacturerName;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}


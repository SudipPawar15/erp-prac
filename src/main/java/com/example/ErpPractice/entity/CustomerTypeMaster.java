package com.example.ErpPractice.entity;



import jakarta.persistence.*;

@Entity
@Table(name = "customer_type_master")
public class CustomerTypeMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_type_id")
    private int customerTypeId;

    @Column(name = "customer_type", length = 100, nullable = false)
    private String customerType;

    @Column(name = "is_active")
    private boolean isActive;

    // --- Getters and Setters ---

    public int getCustomerTypeId() {
        return customerTypeId;
    }

    public void setCustomerTypeId(int customerTypeId) {
        this.customerTypeId = customerTypeId;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(boolean active) {
        isActive = active;
    }
}


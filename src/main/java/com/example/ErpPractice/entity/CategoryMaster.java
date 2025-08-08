package com.example.ErpPractice.entity;



import jakarta.persistence.*;

@Entity
@Table(name = "category_master")
public class CategoryMaster {

    @Id
    @Column(name = "category_id")
    private int categoryId;

    @Column(name = "category_name", length = 100)
    private String categoryName;

    @Column(name = "description", length = 100)
    private String description;

    // --- Constructors ---
    public CategoryMaster() {
    }

    public CategoryMaster(int categoryId, String categoryName, String description) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.description = description;
    }

    // --- Getters and Setters ---
    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}


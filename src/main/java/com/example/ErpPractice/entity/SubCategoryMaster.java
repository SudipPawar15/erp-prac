package com.example.ErpPractice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;



import jakarta.persistence.*;

@Entity
@Table(name = "sub_category_master")
public class SubCategoryMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sub_category_id")
    private int subCategoryId;

    @Column(name = "sub_category_name", length = 50)
    private String subCategoryName;

    @Column(name = "description", length = 100)
    private String description;

    @Column(name = "category_id")
    private Integer categoryId;

  
    public SubCategoryMaster() {
    }

    public SubCategoryMaster(int subCategoryId, String subCategoryName, String description, Integer categoryId) {
        this.subCategoryId = subCategoryId;
        this.subCategoryName = subCategoryName;
        this.description = description;
        this.categoryId = categoryId;
    }

    
    public int getSubCategoryId() {
        return subCategoryId;
    }

    public void setSubCategoryId(int subCategoryId) {
        this.subCategoryId = subCategoryId;
    }

    public String getSubCategoryName() {
        return subCategoryName;
    }

    public void setSubCategoryName(String subCategoryName) {
        this.subCategoryName = subCategoryName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }
}


package com.example.ErpPractice.entity;

import jakarta.persistence.Entity;

import jakarta.persistence.*;


@Entity
@Table(name = "item_master")

public class ItemMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "item_code", nullable = false, unique = true)
    private String itemCode;

    @Column(name = "item_name")
    private String itemName;

    @Column(name = "material")
    private String material;

    @Column(name = "item_type")
    private String itemType;

    @Column(name = "item_sub_type")
    private String itemSubType;

    @Column(name = "hsn_code")
    private String hsnCode;

    @Column(name = "gst_rate")
    private Double gstRate;

    @Column(name = "purchase_cost")
    private Double purchaseCost;

    @Column(name = "selling_price")
    private Double sellingPrice;

    @Column(name = "username")
    private String username;

    @Column(name = "login_branch")
    private String loginBranch;

    @Column(name = "system_entry_date")
    private String systemEntryDate;

    @Column(name = "raw_material")
    private String rawMaterial;

    @Column(name = "sub_category_id")
    private Integer subCategoryId;

    @Column(name = "manufacturer_id")
    private Integer manufacturerId;

    @Column(name = "colour_id")
    private Integer colourId;

    @Column(name = "unit_id")
    private Integer unitId;

    @Column(name = "branch_id")
    private Integer branchId;

    @Column(name = "category_id")
    private Integer categoryId;

    @Column(name = "drawing_no")
    private String drawingNo;

    @Column(name = "specification", length = 500)
    private String specification;
    
   


	

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getItemCode() {
		return itemCode;
	}

	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		this.material = material;
	}

	public String getItemType() {
		return itemType;
	}

	public void setItemType(String itemType) {
		this.itemType = itemType;
	}

	public String getItemSubType() {
		return itemSubType;
	}

	public void setItemSubType(String itemSubType) {
		this.itemSubType = itemSubType;
	}

	public String getHsnCode() {
		return hsnCode;
	}

	public void setHsnCode(String hsnCode) {
		this.hsnCode = hsnCode;
	}

	public Double getGstRate() {
		return gstRate;
	}

	public void setGstRate(Double gstRate) {
		this.gstRate = gstRate;
	}

	public Double getPurchaseCost() {
		return purchaseCost;
	}

	public void setPurchaseCost(Double purchaseCost) {
		this.purchaseCost = purchaseCost;
	}

	public Double getSellingPrice() {
		return sellingPrice;
	}

	public void setSellingPrice(Double sellingPrice) {
		this.sellingPrice = sellingPrice;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getLoginBranch() {
		return loginBranch;
	}

	public void setLoginBranch(String loginBranch) {
		this.loginBranch = loginBranch;
	}

	public String getSystemEntryDate() {
		return systemEntryDate;
	}

	public void setSystemEntryDate(String systemEntryDate) {
		this.systemEntryDate = systemEntryDate;
	}

	public String getRawMaterial() {
		return rawMaterial;
	}

	public void setRawMaterial(String rawMaterial) {
		this.rawMaterial = rawMaterial;
	}

	public Integer getSubCategoryId() {
		return subCategoryId;
	}

	public void setSubCategoryId(Integer subCategoryId) {
		this.subCategoryId = subCategoryId;
	}

	public Integer getManufacturerId() {
		return manufacturerId;
	}

	public void setManufacturerId(Integer manufacturerId) {
		this.manufacturerId = manufacturerId;
	}

	public Integer getColourId() {
		return colourId;
	}

	public void setColourId(Integer colourId) {
		this.colourId = colourId;
	}

	public Integer getUnitId() {
		return unitId;
	}

	public void setUnitId(Integer unitId) {
		this.unitId = unitId;
	}

	public Integer getBranchId() {
		return branchId;
	}

	public void setBranchId(Integer branchId) {
		this.branchId = branchId;
	}

	public Integer getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}

	public String getDrawingNo() {
		return drawingNo;
	}

	public void setDrawingNo(String drawingNo) {
		this.drawingNo = drawingNo;
	}

	public String getSpecification() {
		return specification;
	}

	public void setSpecification(String specification) {
		this.specification = specification;
	}

	public ItemMaster() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ItemMaster(int id, String itemCode, String itemName, String material, String itemType, String itemSubType,
			String hsnCode, Double gstRate, Double purchaseCost, Double sellingPrice, String username,
			String loginBranch, String systemEntryDate, String rawMaterial, Integer subCategoryId,
			Integer manufacturerId, Integer colourId, Integer unitId, Integer branchId, Integer categoryId,
			String drawingNo, String specification) {
		super();
		this.id = id;
		this.itemCode = itemCode;
		this.itemName = itemName;
		this.material = material;
		this.itemType = itemType;
		this.itemSubType = itemSubType;
		this.hsnCode = hsnCode;
		this.gstRate = gstRate;
		this.purchaseCost = purchaseCost;
		this.sellingPrice = sellingPrice;
		this.username = username;
		this.loginBranch = loginBranch;
		this.systemEntryDate = systemEntryDate;
		this.rawMaterial = rawMaterial;
		this.subCategoryId = subCategoryId;
		this.manufacturerId = manufacturerId;
		this.colourId = colourId;
		this.unitId = unitId;
		this.branchId = branchId;
		this.categoryId = categoryId;
		this.drawingNo = drawingNo;
		this.specification = specification;
		
	}

	
    
}

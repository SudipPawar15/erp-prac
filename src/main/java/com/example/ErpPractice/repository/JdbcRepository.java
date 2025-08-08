package com.example.ErpPractice.repository;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.ErpPractice.entity.ItemMaster;

@Repository
public class JdbcRepository {

	@Autowired
	JdbcManager jdbcManager;
	
	public List<ItemMaster> getAll() {
	    List<ItemMaster> items = new ArrayList<>();

	    try (Connection conn = jdbcManager.getConnection();
	         CallableStatement query = conn.prepareCall("CALL master_item_master_getAll()");
	         ResultSet rs = query.executeQuery()) {

	        while (rs.next()) {
	            ItemMaster item = new ItemMaster();

	            item.setId(rs.getInt("id"));
	            item.setItemCode(rs.getString("item_code"));
	            item.setItemName(rs.getString("item_name"));
	            item.setMaterial(rs.getString("material"));
	            item.setItemType(rs.getString("item_type"));
	            item.setItemSubType(rs.getString("item_sub_type"));
	            item.setHsnCode(rs.getString("hsn_code"));
	            item.setGstRate(rs.getDouble("gst_rate"));
	            item.setPurchaseCost(rs.getDouble("purchase_cost"));
	            item.setSellingPrice(rs.getDouble("selling_price"));
	            item.setUsername(rs.getString("username"));
	            item.setLoginBranch(rs.getString("login_branch"));
	            item.setSystemEntryDate(rs.getString("system_entry_date"));
	            item.setRawMaterial(rs.getString("raw_material"));
	            item.setSubCategoryId(rs.getInt("sub_category_id"));
	            item.setManufacturerId(rs.getInt("manufacturer_id"));
	            item.setColourId(rs.getInt("colour_id"));
	            item.setUnitId(rs.getInt("unit_id"));
	            item.setBranchId(rs.getInt("branch_id"));
	            item.setCategoryId(rs.getInt("category_id"));
	            item.setDrawingNo(rs.getString("drawing_no"));
	            item.setSpecification(rs.getString("specification"));

	            items.add(item);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return items;
	}
	
	public ItemMaster getById(int id) {
	    ItemMaster item = null;

	    try (Connection conn = jdbcManager.getConnection();
	         CallableStatement stmt = conn.prepareCall("CALL master_item_master_getById(?)")) {

	        stmt.setInt(1, id);

	        try (ResultSet rs = stmt.executeQuery()) {
	            if (rs.next()) {
	                item = new ItemMaster();
	                item.setId(rs.getInt("id"));
	                item.setItemCode(rs.getString("item_code"));
	                item.setItemName(rs.getString("item_name"));
	                item.setMaterial(rs.getString("material"));
	                item.setItemType(rs.getString("item_type"));
	                item.setItemSubType(rs.getString("item_sub_type"));
	                item.setHsnCode(rs.getString("hsn_code"));
	                item.setGstRate(rs.getDouble("gst_rate"));
	                item.setPurchaseCost(rs.getDouble("purchase_cost"));
	                item.setSellingPrice(rs.getDouble("selling_price"));
	                item.setUsername(rs.getString("username"));
	                item.setLoginBranch(rs.getString("login_branch"));
	                item.setSystemEntryDate(rs.getString("system_entry_date"));
	                item.setRawMaterial(rs.getString("raw_material"));
	                item.setSubCategoryId(rs.getInt("sub_category_id"));
	                item.setManufacturerId(rs.getInt("manufacturer_id"));
	                item.setColourId(rs.getInt("colour_id"));
	                item.setUnitId(rs.getInt("unit_id"));
	                item.setBranchId(rs.getInt("branch_id"));
	                item.setCategoryId(rs.getInt("category_id"));
	                item.setDrawingNo(rs.getString("drawing_no"));
	                item.setSpecification(rs.getString("specification"));
	            }
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return item;
	}
	 
	public void insertItem(ItemMaster item) {
	    try (Connection conn = jdbcManager.getConnection();
	         CallableStatement stmt = conn.prepareCall("CALL master_item_master_save(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)")) {

	        stmt.setString(1, item.getItemName());
	        stmt.setString(2, item.getMaterial());
	        stmt.setString(3, item.getItemType());
	        stmt.setString(4, item.getItemSubType());
	        stmt.setString(5, item.getHsnCode());
	        stmt.setDouble(6, item.getGstRate());
	        stmt.setDouble(7, item.getPurchaseCost());
	        stmt.setDouble(8, item.getSellingPrice());
	        stmt.setString(9, item.getUsername());
	        stmt.setString(10, item.getLoginBranch());
	        stmt.setString(11, item.getSystemEntryDate());
	        stmt.setString(12, item.getRawMaterial());
	        stmt.setInt(13, item.getSubCategoryId());
	        stmt.setInt(14, item.getManufacturerId());
	        stmt.setInt(15, item.getColourId());
	        stmt.setInt(16, item.getUnitId());
	        stmt.setInt(17, item.getBranchId());
	        stmt.setInt(18, item.getCategoryId());
	        stmt.setString(19, item.getDrawingNo());
	        stmt.setString(20, item.getSpecification());

	        stmt.execute();

	        

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public void updateItem(ItemMaster item) {
	    try (Connection conn = jdbcManager.getConnection();
	         CallableStatement stmt = conn.prepareCall("CALL master_item_master_update(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)")) {

	        stmt.setInt(1, item.getId());
	        stmt.setInt(2, item.getBranchId());
	        stmt.setInt(3, item.getCategoryId());
	        stmt.setInt(4, item.getColourId());
	        stmt.setString(5, item.getDrawingNo());
	        stmt.setDouble(6, item.getGstRate());
	        stmt.setString(7, item.getHsnCode());
	        stmt.setString(8, item.getItemCode());
	        stmt.setString(9, item.getItemName());
	        stmt.setString(10, item.getItemSubType());
	        stmt.setString(11, item.getItemType());
	        stmt.setString(12, item.getLoginBranch());
	        stmt.setInt(13, item.getManufacturerId());
	        stmt.setString(14, item.getMaterial());
	        stmt.setDouble(15, item.getPurchaseCost());
	        stmt.setString(16, item.getRawMaterial());
	        stmt.setDouble(17, item.getSellingPrice());
	        stmt.setString(18, item.getSpecification());
	        stmt.setInt(19, item.getSubCategoryId());
	        stmt.setString(20, item.getSystemEntryDate());
	        stmt.setInt(21, item.getUnitId());
	        stmt.setString(22, item.getUsername());

	        stmt.executeUpdate();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public void deleteById(int id)
	{
		try(Connection conn = jdbcManager.getConnection();
				CallableStatement stmt = conn.prepareCall("CALL master_item_master_deleteById(?)");
				
				)
		{
			stmt.setInt(1, id);
			stmt.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}



}

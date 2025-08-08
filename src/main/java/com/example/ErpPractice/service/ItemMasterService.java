package com.example.ErpPractice.service;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ErpPractice.DTO.ItemMasterProjection;
import com.example.ErpPractice.entity.ItemMaster;
import com.example.ErpPractice.hibernateutil.HibernateUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import jakarta.transaction.Transactional;

@Service
public class ItemMasterService {

	@Autowired
	HibernateUtil hibernateUtil;
	
	@Autowired
	EntityManager em;
	
	public String getNextItemCode()
	{
		StoredProcedureQuery query = em.createStoredProcedureQuery("master_item_master_generateNextItemCode");
		query.registerStoredProcedureParameter(1, String.class, ParameterMode.OUT);
		query.execute();
		String code = (String) query.getOutputParameterValue(1);
		return code;//this is the sevice method
	}
	
	@Transactional
	public void saveItemMaster(ItemMaster item)
	{
		SessionFactory sessionFactory = hibernateUtil.getSessionFactory();
		Session session = sessionFactory.openSession();
		
		Transaction transaction = null;
		
		transaction = session.beginTransaction();
		
		try {
			 session.createNativeQuery("CALL master_item_master_save(:item_name, :material, :item_type, :item_sub_type, " +
		                ":hsn_code, :gst_rate, :purchase_cost, :selling_price, :username, :login_branch, :system_entry_date, " +
		                ":raw_material, :sub_category_id, :manufacturer_id, :colour_id, :unit_id, :branch_id, :category_id, " +
		                ":drawing_no, :specification)", ItemMaster.class)
		            .setParameter("item_name", item.getItemName())
		            .setParameter("material", item.getMaterial())
		            .setParameter("item_type", item.getItemType())
		            .setParameter("item_sub_type", item.getItemSubType())
		            .setParameter("hsn_code", item.getHsnCode())
		            .setParameter("gst_rate", item.getGstRate())
		            .setParameter("purchase_cost", item.getPurchaseCost())
		            .setParameter("selling_price", item.getSellingPrice())
		            .setParameter("username", item.getUsername())
		            .setParameter("login_branch", item.getLoginBranch())
		            .setParameter("system_entry_date", item.getSystemEntryDate())
		            .setParameter("raw_material", item.getRawMaterial())
		            .setParameter("sub_category_id", item.getSubCategoryId())
		            .setParameter("manufacturer_id", item.getManufacturerId())
		            .setParameter("colour_id", item.getColourId())
		            .setParameter("unit_id", item.getUnitId())
		            .setParameter("branch_id", item.getBranchId())
		            .setParameter("category_id", item.getCategoryId())
		            .setParameter("drawing_no", item.getDrawingNo())
		            .setParameter("specification", item.getSpecification())
		            .executeUpdate();
		}
		catch(Exception e)
		{
			if (transaction != null) transaction.rollback();
			e.printStackTrace();
		}
		finally {
			session.close();
		}
		    
		
			
		}
	
	public List<ItemMaster> getAll() {
	    SessionFactory sessionFactory = hibernateUtil.getSessionFactory();
	    Session session = sessionFactory.openSession();

	    Transaction transaction = null;
	    List<ItemMaster> itemMaster = null;

	    try {
	        transaction = session.beginTransaction();
	        itemMaster = session
	            .createNativeQuery("CALL master_item_master_getAll()", ItemMaster.class)
	            .getResultList();
	        transaction.commit();
	    } catch (Exception e) {
	        if (transaction != null) transaction.rollback();
	        e.printStackTrace();
	    } finally {
	        session.close();
	    }

	    return itemMaster;
	}

	
	public void deleteById(int id)
	{
		SessionFactory sessionFactory = hibernateUtil.getSessionFactory();
		 
		Session session = sessionFactory.openSession();
		
		Transaction transaction = null;
		
		try
		{
			transaction = session.beginTransaction();
			session.createNativeQuery("CALL master_item_master_deleteById(:id)",ItemMaster.class)
			.setParameter("id", id)
			.executeUpdate();
			transaction.commit();
		}
		catch(Exception e)
		{
			if(transaction!=null) transaction.rollback();
			e.printStackTrace();
		}
		finally
		{
			session.close();
		}
		
				
	}
	
	public ItemMaster getById(int id)
	{
		SessionFactory sessionFactory = hibernateUtil.getSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = null;
		ItemMaster item = null;
		
		try
		{
			transaction = session.beginTransaction();
			
			item = session.createNativeQuery("CALL master_item_master_getById(:id)", ItemMaster.class)
			.setParameter("id", id)
			.getSingleResult();
			
			transaction.commit();
		}
		catch(Exception e)
		{
			if(transaction!=null)transaction.rollback();
			
			e.printStackTrace();
		}
		finally
		{
			session.close();
		}
		return item;
	}
	
	public void updateItemMaster(ItemMaster item) {
	    SessionFactory sessionFactory = hibernateUtil.getSessionFactory();
	    Session session = sessionFactory.openSession();
	    
	    Transaction transaction = null;
	    
	    try {
	        transaction = session.beginTransaction();

	        session.createNativeQuery("CALL master_item_master_update(:p_id, :p_branch_id, :p_category_id, :p_colour_id, :p_drawing_no, " +
	                                  ":p_gst_rate, :p_hsn_code, :p_item_code, :p_item_name, :p_item_sub_type, :p_item_type, " +
	                                  ":p_login_branch, :p_manufacturer_id, :p_material, :p_purchase_cost, :p_raw_material, " +
	                                  ":p_selling_price, :p_specification, :p_sub_category_id, :p_system_entry_date, " +
	                                  ":p_unit_id, :p_username)", ItemMaster.class)
	            .setParameter("p_id", item.getId())
	            .setParameter("p_branch_id", item.getBranchId())
	            .setParameter("p_category_id", item.getCategoryId())
	            .setParameter("p_colour_id", item.getColourId())
	            .setParameter("p_drawing_no", item.getDrawingNo())
	            .setParameter("p_gst_rate", item.getGstRate())
	            .setParameter("p_hsn_code", item.getHsnCode())
	            .setParameter("p_item_code", item.getItemCode())
	            .setParameter("p_item_name", item.getItemName())
	            .setParameter("p_item_sub_type", item.getItemSubType())
	            .setParameter("p_item_type", item.getItemType())
	            .setParameter("p_login_branch", item.getLoginBranch())
	            .setParameter("p_manufacturer_id", item.getManufacturerId())
	            .setParameter("p_material", item.getMaterial())
	            .setParameter("p_purchase_cost", item.getPurchaseCost())
	            .setParameter("p_raw_material", item.getRawMaterial())
	            .setParameter("p_selling_price", item.getSellingPrice())
	            .setParameter("p_specification", item.getSpecification())
	            .setParameter("p_sub_category_id", item.getSubCategoryId())
	            .setParameter("p_system_entry_date", item.getSystemEntryDate())
	            .setParameter("p_unit_id", item.getUnitId())
	            .setParameter("p_username", item.getUsername())
	            .executeUpdate();

	        transaction.commit();
	    } catch (Exception e) {
	        if (transaction != null) transaction.rollback();
	        e.printStackTrace();
	    } finally {
	        session.close();
	    }
	}
	
	//EntityManager
	
	public List<ItemMasterProjection> getAllEm()
	{
		
		List<ItemMasterProjection> items = em.createNativeQuery("CALL master_item_master_getAll()", ItemMasterProjection.class)
				.getResultList();
		return items;
	}
	
	@Transactional
	public void deleteEm(int id)
	{
		em.createNativeQuery("CALL master_item_master_deleteById(:id)")
		.setParameter("id", id)
		.executeUpdate();
	}
		
	@Transactional
	public void insertItemEm(ItemMaster item) {
	    em.createNativeQuery("CALL master_item_master_save(:itemName, :material, :itemType, :itemSubType, " +
	            ":hsnCode, :gstRate, :purchaseCost, :sellingPrice, :username, :loginBranch, :systemEntryDate, " +
	            ":rawMaterial, :subCategoryId, :manufacturerId, :colourId, :unitId, :branchId, :categoryId, " +
	            ":drawingNo, :specification)")
	        .setParameter("itemName", item.getItemName())
	        .setParameter("material", item.getMaterial())
	        .setParameter("itemType", item.getItemType())
	        .setParameter("itemSubType", item.getItemSubType())
	        .setParameter("hsnCode", item.getHsnCode())
	        .setParameter("gstRate", item.getGstRate())
	        .setParameter("purchaseCost", item.getPurchaseCost())
	        .setParameter("sellingPrice", item.getSellingPrice())
	        .setParameter("username", item.getUsername())
	        .setParameter("loginBranch", item.getLoginBranch())
	        .setParameter("systemEntryDate", item.getSystemEntryDate())
	        .setParameter("rawMaterial", item.getRawMaterial())
	        .setParameter("subCategoryId", item.getSubCategoryId())
	        .setParameter("manufacturerId", item.getManufacturerId())
	        .setParameter("colourId", item.getColourId())
	        .setParameter("unitId", item.getUnitId())
	        .setParameter("branchId", item.getBranchId())
	        .setParameter("categoryId", item.getCategoryId())
	        .setParameter("drawingNo", item.getDrawingNo())
	        .setParameter("specification", item.getSpecification())
	        .executeUpdate();
	}

	@Transactional
	public void updateItemEm(ItemMaster item) {
	    em.createNativeQuery("CALL master_item_master_update(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)")
	        .setParameter(1, item.getId())
	        .setParameter(2, item.getBranchId())
	        .setParameter(3, item.getCategoryId())
	        .setParameter(4, item.getColourId())
	        .setParameter(5, item.getDrawingNo())
	        .setParameter(6, item.getGstRate())
	        .setParameter(7, item.getHsnCode())
	        .setParameter(8, item.getItemCode())       
	        .setParameter(9, item.getItemName())
	        .setParameter(10, item.getItemSubType())
	        .setParameter(11, item.getItemType())
	        .setParameter(12, item.getLoginBranch())
	        .setParameter(13, item.getManufacturerId())
	        .setParameter(14, item.getMaterial())
	        .setParameter(15, item.getPurchaseCost())
	        .setParameter(16, item.getRawMaterial())
	        .setParameter(17, item.getSellingPrice())
	        .setParameter(18, item.getSpecification())
	        .setParameter(19, item.getSubCategoryId())
	        .setParameter(20, item.getSystemEntryDate())
	        .setParameter(21, item.getUnitId())
	        .setParameter(22, item.getUsername())
	        .executeUpdate();
	}

	}


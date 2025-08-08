package com.example.ErpPractice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ErpPractice.DTO.ItemMasterProjection;
import com.example.ErpPractice.entity.AdminBranchMaster;
import com.example.ErpPractice.entity.CategoryMaster;
import com.example.ErpPractice.entity.ColourMaster;
import com.example.ErpPractice.entity.ItemMaster;
import com.example.ErpPractice.entity.ManufacturerMaster;
import com.example.ErpPractice.entity.SubCategoryMaster;
import com.example.ErpPractice.entity.UnitMaster;
import com.example.ErpPractice.repository.JdbcRepository;
import com.example.ErpPractice.service.AdminBranchMasterService;
import com.example.ErpPractice.service.CategoryService;
import com.example.ErpPractice.service.ColourMasterService;
import com.example.ErpPractice.service.ItemMasterService;
import com.example.ErpPractice.service.ItemMasterServiceJPA;
import com.example.ErpPractice.service.ManufacturerMasterService;
import com.example.ErpPractice.service.SubCategorySevice;
import com.example.ErpPractice.service.UnitMasterService;

@RestController
//@RequestMapping("/item")
@CrossOrigin("*")
public class ItemMasterController {

	@Autowired
	AdminBranchMasterService branchService;
	
	@Autowired
	ColourMasterService colourService;
	
	@Autowired
	ManufacturerMasterService manufacturerService;
	
	@Autowired
	UnitMasterService unitMasterService;
	
	@Autowired
	ItemMasterService itemMasterService;
	
	@Autowired
	ItemMasterServiceJPA jpaService;
	
	@Autowired
	JdbcRepository jdbcservice;
	
	@Autowired
	CategoryService catService;
	
	@Autowired
	SubCategorySevice subCatService;
	
	@PostMapping("/save")
    public ResponseEntity<String> saveItem(@RequestBody ItemMaster item) {
        try {
            itemMasterService.saveItemMaster(item);
            return ResponseEntity.ok("Item saved successfully using stored procedure.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error saving item: " + e.getMessage());
        }
    }
	
	@GetMapping("/listAllItems")
	public List<ItemMaster> getAll()
	{
		return itemMasterService.getAll();
	}
	
	@DeleteMapping("/deleteItem{id}")
	public void deleteItem(@PathVariable int id)
	{
		 itemMasterService.deleteById(id);
	}
	
	@GetMapping("/getById{id}")
	public ItemMaster getById(@PathVariable int id)
	{
		return itemMasterService.getById(id);
	}
	
	@PutMapping("/updateItem")
	public void ItemMaster(@RequestBody ItemMaster item)
	{
		itemMasterService.updateItemMaster(item);
	}
	
	//JDBC
	
	@GetMapping("/getAllJDBC")
	public List<ItemMaster> getAllJDBC()
	{
		return jdbcservice.getAll();
	}
	
	@GetMapping("/getByIdJDBC/{id}")
	public ItemMaster getByIdJDBC(@PathVariable int id)
	{
		return jdbcservice.getById(id);
	}
	
	@PostMapping("/saveItembyJDBC")
	public void insertItemJDBC(@RequestBody ItemMaster item)
	{
		jdbcservice.insertItem(item);
	}
	
	@PutMapping("/updateitemJDBC")
	public  void updateItem(@RequestBody ItemMaster item)
	{
		jdbcservice.updateItem(item);
	}
	
	@DeleteMapping("/deleteitemJDBC/{id}")
	public  void updateItem(@PathVariable int id)
	{
		jdbcservice.deleteById(id);
	}
	
	//JPA
	
	@GetMapping("/getAllBranches")
	public List<AdminBranchMaster> getAllBranch()
	{
		return branchService.getAllBranch();
	}
	
	@GetMapping("/getAllUnits")
	public List<UnitMaster> getAllUnits()
	{
		return unitMasterService.getAllUnit();
	}
	@GetMapping("/getAllColours")
	public List<ColourMaster> getAllColours()
	{
		return colourService.getAllColours();
	}
	
	@GetMapping("/getAllManufacturers")
	public List<ManufacturerMaster> getAllManufacturer()
	{
		return manufacturerService.getAllManufacturer();
	}
	
	@GetMapping("/findallbyjpa")
	public List<ItemMasterProjection> findAll()
	{
		return jpaService.getAllNative();
	}
	
	@DeleteMapping("/deletebyjpa/{id}")
	public void deleteByJPA(@PathVariable int id)
	{
		jpaService.deleteByIdJPA(id);
	}
	
	@PutMapping("/updateitembyjpa")
	public void updatebyJpa(@RequestBody ItemMaster item)
	{
		jpaService.updateByJPA(item);
	}
	
	@PostMapping("/saveByJpa")
	public void saveByJpa(@RequestBody ItemMaster item)
	{
		jpaService.saveByJPA(item);
	}
	
	@GetMapping("/checkItemNameExists/{itemName}")
	public boolean itemExist(@PathVariable String itemName)
	 {
		 return jpaService.itemExist(itemName);
	 }
	//EntityManager
	
	@GetMapping("/generateNextItemCode")
	public String generateNextItemCode()
	{
		System.out.println("✅ getNextItemCode endpoint was called!");
		return itemMasterService.getNextItemCode();//this is what i am calling
	}
	
	@GetMapping("/getallem")
	public List<ItemMasterProjection> getAllItems()
	{
		return itemMasterService.getAllEm();
	}
	
	@DeleteMapping("/deletebyidem/{id}")
	public void deleteByIdEm(@PathVariable int id)
	{
		itemMasterService.deleteEm(id);
	}
	
	@PostMapping("/saveitembyem")
	public void saveItemEm(@RequestBody ItemMaster item)
	{
		itemMasterService.insertItemEm(item);
	}
	
	@PutMapping("/updateitembyem")
	public void updatebyem(@RequestBody ItemMaster item)
	{
		itemMasterService.updateItemEm(item);
	}
	
	//cate jpa
	@GetMapping("/getAllCategories")
	public List<CategoryMaster> getAllCate()
	{
		return catService.getAllCategories();
		
	}
	
	@GetMapping("/getAllSubCategories")
	public List<SubCategoryMaster> getAllSubCate()
	{
		return subCatService.getAllSubCategory();
		
	}
	
}

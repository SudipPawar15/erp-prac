package com.example.ErpPractice.hibernateutil;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Component;

import com.example.ErpPractice.entity.ItemMaster;

@Component
public class HibernateUtil {

	public HibernateUtil() {
		super();
		// TODO Auto-generated constructor stub
	}
 SessionFactory session;
 
 public SessionFactory getSessionFactory()
 {
	 return  session= new Configuration().configure().addAnnotatedClass(ItemMaster.class).buildSessionFactory();
	 
 }
 
 
	
	
}

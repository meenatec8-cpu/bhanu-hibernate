package com.learning.hbn;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;

import com.learning.hbn.entity.Employee;

public class Main {
    public static void main(String[] args) {
	  
    	
//    	Employee emp = new Employee(1,"mukesh", "male",23999);
//  
//    	Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
//   SessionFactory sessionFactory  =cfg.buildSessionFactory();
//   Session session = sessionFactory.openSession();
//   
//   
// Transaction tx = session.beginTransaction();
//   session.persist(emp);
//   
//    tx.commit();
//    
    

//	Employee emp = new Employee(1,"Mukesh","male",98000);
    	
	Employee emp = new Employee(1,"lokesh","male",98000);
	
//	SessionFactory sessionFactory = new Configuration().configure("hibernate.cfg1.xml").buildSessionFactory();
	
//	StandardServiceRegistry  ssr = new StandardServiceRegistryBuilder().configure("hibernate.cfg1.xml").build();
//	Metadata meta  = new MetadataSources(ssr).getMetadataBuilder().build();

	
	
	SessionFactory sessionFactory = new MetadataSources(new StandardServiceRegistryBuilder().configure("hibernate.cfg1.xml").build()).getMetadataBuilder().build().buildSessionFactory();
	
	Session session = sessionFactory.openSession();
	Transaction tx = session.beginTransaction();
	
	
	session.persist(emp);
	tx.commit(); 
    }
}

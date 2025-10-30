package com.Product_Inventory_System;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import java.util.*;

public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc = new Scanner(System.in);
    	StandardServiceRegistry registory = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
    	
    	SessionFactory sessionfactory = new MetadataSources(registory).buildMetadata().buildSessionFactory();
    	
    	
    	while(true) {
    	System.out.println("1.Insert a New Product ");
    	System.out.println("2.Fetch Product By Id ");
    	System.out.println("3.Update Product Quantity ");
    	System.out.println("4.Delete Product By Id ");
    	System.out.println("5.Exit ");
    	System.out.print("Enter Your Choice : ");
    	int choice = Integer.parseInt(sc.nextLine());
    	int a = 0;
    	
    	switch(choice) {
    	case 1:
    		System.out.println("____Enter Products Details ___");
    		System.out.print("Id : ");
    	    int id = Integer.parseInt(sc.nextLine());
    	    
    	    System.out.print("Name : ");
    	    String name = sc.nextLine();
    	    
    	    System.out.print("Category : ");
    	    String Category = sc.nextLine();
    	    
    	    System.out.print("Price : ");
    	    double salary  = Double.parseDouble(sc.nextLine());
    	    
    	    System.out.print("Quantity : ");
    	    int quantity = Integer.parseInt(sc.nextLine());
    	    
    	    Product pro = new Product(id,name,Category,salary,quantity);
    	    Session session = sessionfactory.openSession();
        	Transaction tx = session.beginTransaction();
    	    session.persist(pro);
    	    tx.commit();
    	    session.close();
    	    
    	    System.out.println("Product is Added Successfully !");
    	    break;
    	    
    	    
    	case 2:
    		
    		System.out.print("Enter the Product Id : ");
    		int ed = Integer.parseInt(sc.nextLine());
    		Session session1 = sessionfactory.openSession();
    		Product obj = session1.get(Product.class, ed);
    		System.out.println("Product Detail --");
    		System.out.println(obj);
    		session1.close();
    		break;
    		
    		
    	case 3:
    		System.out.print("Enter the Product Id : ");
    		int idd = Integer.parseInt(sc.nextLine());
    		
    		System.out.print("Enter the New Quantity : ");
    		int quan = Integer.parseInt(sc.nextLine());
    		
    		Session session2 = sessionfactory.openSession();
    		Transaction tx1 = session2.beginTransaction();
    		Product obj1 = session2.get(Product.class, idd);
    		
    		if(obj1!=null) {
    			obj1.setQuantity(quan);
    			session2.merge(obj1);
    			System.out.println("Quantity Updated Successfully !");
    		}
    		else {
    			System.out.println("Record Not Found !!");
    		}
    		
    		tx1.commit();
    		session2.close();
    		break; 	
    		
    		
    		
    	case 4:
    		
    		System.out.print("Enter the Product Id : ");
    		int de = Integer.parseInt(sc.nextLine());
    		
    		Session session3 = sessionfactory.openSession();
    		Transaction tx3 = session3.beginTransaction();
    		Product obj3 = session3.get(Product.class, de);
    		
    		if(obj3!=null) {
    			
    			session3.remove(obj3);
    			System.out.println("Product Remove Successfully !");
    		}
    		else {
    			System.out.println("Record Not Found !!");
    		}
    		
    		tx3.commit();
    		session3.close();
    		break; 
    		
    	case 5 :
    		System.out.println("Exit !");
    		a =1;
    		break;
    	}
    	
    	if(a==1) {
    		break;
    	}
    	}
    	
    	sessionfactory.close();
    }
}

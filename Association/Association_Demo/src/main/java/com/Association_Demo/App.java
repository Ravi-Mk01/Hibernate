package com.Association_Demo;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class App {
	public static void main(String[] args) {
		System.out.println("Hello World!");

		Scanner sc = new Scanner(System.in);
		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
		SessionFactory sessionfactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		Session session = sessionfactory.openSession();
		Transaction tx = session.beginTransaction();
  
		/*Laptop laptop = new Laptop(111,"lenovo");
		
		Student s1 = new Student();
		s1.setRollno(101);
		s1.setName("Deepika");
		s1.setMarks(88);
		s1.setLaptop(laptop);
		session.persist(s1);
		
       Laptop laptop1 = new Laptop(102,"Dell");
		
		Student s1 = new Student();
		s1.setRollno(102);
		s1.setName("Raj");
		s1.setMarks(88);
		s1.setLaptop(laptop1);
		session.persist(s1);
	
		Student obj = session.get(Student.class, 101);
		System.out.println("Name : "+obj.getName());
		System.out.println("Laptop _ "+ obj.getLaptop().getName());
		
	 
		 
		Student s = session.get(Student.class, 101);
		if(s!=null) {
			session.remove(s);
			System.out.println("Deleted S...");
		}
		else {
		   System.out.println("Record Not Found ! ");
		}
		*/  
		Student s = session.get(Student.class, 102);
		s.setName("Rahsmika");
		s.getLaptop().setName("HP");
		
		session.merge(s);


		tx.commit();
		session.close();
	}
}

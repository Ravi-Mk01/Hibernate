package com.Many_Many;

import java.util.Date;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc = new Scanner(System.in);
		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
		SessionFactory sessionfactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		Session session = sessionfactory.openSession();
		Transaction tx = session.beginTransaction();
		
		Product p1 = new Product();
		p1.setId(101);
		p1.setName("LED");
		p1.setPrice(600);
		
		Product p2 = new Product();
		p2.setId(102);
		p2.setName("LCD");
		p2.setPrice(6000);
		
		Order o1 = new Order();
		o1.setOid(2210);
		o1.setPurchaseDate(new Date());
		
		tx.commit();
		session.close();
		sessionfactory.close();
    }
}

package com.Books;

/**
 * Hello world!
 *
 */
import java.util.*;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.internal.build.AllowSysOut;
import org.hibernate.query.Query;



public class App 
{
    public static void main( String[] args )
    {
      Scanner sc = new Scanner(System.in);
      StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
              .configure("hibernate.cfg.xml")
              .build();
	  SessionFactory sessionfactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();
      
	  while(true) {
		  System.out.println("Wellcome !!");
		  System.out.println("What you Want  ?");
		  System.out.println(" 1. Insert Book ");
		  System.out.println(" 2. Retriev All Book ");
		  System.out.println(" 3. Search Book by Tittle");
		  System.out.println(" 4. Search Book by Name ");
		  System.out.println(" 5. Update Book Price");
		  System.out.println(" 6. Exit..");
		  System.out.print(" Please Enter Your Choice : ");
		  int choice = Integer.parseInt(sc.nextLine());
		  int x = 0;
		  if(choice <1 && choice >7) {
			  System.out.println("Invalid Choice !!");
		  }
		  else {
			  switch(choice) {
			  case 1:
				  System.out.println("Enter Book Details ..");
				  System.out.print(" Id : ");
				  int id = Integer.parseInt(sc.nextLine());
				  
				  System.out.print(" Name : ");
				  String name  = sc.nextLine();
				  
				  System.out.print(" Tittle : ");
				  String tittle  = sc.nextLine();
				  
				  System.out.print(" Price : ");
				  double price = Double.parseDouble(sc.nextLine());
				  
				  Book book = new Book(id,name,tittle,price);
				  
				  Session session1 = sessionfactory.openSession();
				  Transaction tx1 = session1.beginTransaction();
				  
				  session1.persist(book);
				  tx1.commit();
				  session1.close();
				  System.out.println("Book Added Successfully ...");
				  
				  break;
				  
			  case 2:
				  System.out.println("Book Details ____");
				  Session session2 = sessionfactory.openSession();
				  Transaction tx2 = session2.beginTransaction();
				  String q = "From Book";
				  Query query = session2.createQuery(q,Book.class);
				  
				  List<Book> list = query.getResultList();
				  for(Book a : list) {
					  System.out.println(a);  
				  }
				  tx2.commit();
				  session2.close();
				  
				  break;
				  
			  case 3:
				  System.out.print("Enter the Book Tittle : ");
				  String title = sc.nextLine();
				  
				  Session session3 = sessionfactory.openSession();
				  Transaction tx3 = session3.beginTransaction();
				  String q1 = "From Book where tittle = :tl";
				  Query query1 = session3.createQuery(q1,Book.class);
				  query1.setParameter("tl", title);
				  List<Book> list1 = query1.getResultList();
				  for(Book a : list1) {
					  System.out.println(a);  
				  }
				  tx3.commit();
				  session3.close();				  
				  break;
				  
				
			  case 4:
				  
				  System.out.print("Enter the Book Name : ");
				  String nam = sc.nextLine();
				  
				  Session session4 = sessionfactory.openSession();
				  Transaction tx4 = session4.beginTransaction();
				  String q2 = "From Book where name = :tl";
				  Query query2 = session4.createQuery(q2,Book.class);
				  query2.setParameter("tl", nam);
				  List<Book> list2 = query2.getResultList();
				  for(Book a : list2) {
					  System.out.println(a);  
				  }
				  tx4.commit();
				  session4.close();				  
				  break;
				  
			  case 5:
				  System.out.print("Enter the Book Tittle : ");
				  String tite = sc.nextLine();
				  
				  System.out.print("Enter the Book New Price : ");
				  double p = Double.parseDouble(sc.nextLine());
				  
				  Session session5 = sessionfactory.openSession();
				  Transaction tx5 = session5.beginTransaction();
				  
				  String q3 = "UPDATE Book SET price = :prices WHERE tittle = :tile";
				  Query query3 = session5.createQuery(q3,Book.class);
				  query3.setParameter("prices",p );
				  query3.setParameter("tile",tite );
				 
				  tx5.commit();
				  session5.close();				  
				  break;
				  
			  case 6:
				 System.out.println("Exit.....");
				 x = 1;
				 break;
			  }
			  
			  if(x==1) {
				  break;
			  }
		  }
	  }
		
    }
}

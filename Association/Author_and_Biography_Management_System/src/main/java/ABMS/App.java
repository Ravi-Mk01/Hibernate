package ABMS;
/*
 ONE TO ONE


1.
Assignment: Author and Biography Management System

Scenario Overview:
A publishing company wants to maintain detailed records of its authors and their biographies. Every author has a unique biography, and each biography belongs to exactly one author. The company wants to be able to add, view, update, and delete authors along with their biographies in the system.

Key Points:

The relationship is one-to-one and unidirectional:

The Author entity knows about the Biography.

The Biography entity does not have a reference to the Author.

Any changes to the Author (like deletion) should also reflect on the Biography, if cascade operations are applied.

Entities & Attributes:

Author

id (integer, primary key)

name (string)

email (string)

biography (reference to Biography entity)

Biography

id (integer, primary key)

bioText (string, description of the author)

awards (string, list of awards or achievements)

Functional Requirements:

Create (Insert):

Add a new author along with their biography.

Ensure the biography is automatically persisted when the author is saved (cascade).

Read (Select):

Retrieve author details along with the associated biography.

Ability to list all authors and their biographies.

Update:

Update author details like name and email.

Update biography details like bioText or awards.

Delete:

Delete an author from the system.

Automatically delete the associated biography if cascade operations are applied.


 */

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.internal.build.AllowSysOut;
import org.hibernate.query.Query;

public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
		SessionFactory sessionfactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		while (true) {
			System.out.println();
			System.out.println("====== Welcome To Author and Biography Management System======");
			System.out.println();
			System.out.println();
			System.out.println("1. Add a new author along with their Biography");
			System.out.println("2. Retrieve author details along with the associated biography.");
			System.out.println("3. Ability to list all authors and their biographies.");
			System.out.println("4. Update author details like name and email.");
			System.out.println("5. Update biography details like bioText or awards.");
			System.out.println("6. Delete an author from the system.");
			System.out.println("7. Exit ");
			System.out.println();

			System.out.print("Enter Your Choice : ");
			int choice = Integer.parseInt(sc.nextLine());
			int x = 0;

			switch (choice) {

			case 1: {
				System.out.println("____Fill Author Details____");

				System.out.print("ID    : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.print("Name  : ");
				String name = sc.nextLine();

				System.out.print("Email : ");
				String email = sc.nextLine();

				System.out.println();

				System.out.println("____Fill Boigraphy Details____");

				System.out.print("ID                             : ");
				int ed = Integer.parseInt(sc.nextLine());

				System.out.print("Description of the author      : ");
				String biotext = sc.nextLine();

				System.out.print("List of awards or achievements : ");
				String awards = sc.nextLine();
				sc.nextLine();

				Biography bio = new Biography(ed, biotext, awards);

				Author author = new Author(id, name, email, bio);

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				session.persist(author);
				tx.commit();
				session.close();
				System.out.println("Details Added Successfully !!");
				System.out.println();
				break;
			}

			case 2: {

				System.out.print("Enter the Authore Name : ");
				String auth = sc.nextLine();

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				String a = "from Author where name =:nam";
				Query query = session.createQuery(a, Author.class);
				query.setParameter("nam", auth);

				List<Author> list = query.getResultList();

				for (Author u : list) {
					String name = u.getName();
					int d = u.getId();

					String b = "from Biography b where b.id =:id";
					Query q = session.createQuery(b, Biography.class);
					q.setParameter("id", d);
					List<Biography> l = q.getResultList();

					for (Biography c : l) {
						System.out.println("Id : " + d);
						System.out.println("Name : " + name);
						System.out.println("Description of the author      : " + c.getBioText());
						System.out.println("List of awards or achievements : " + c.getAwards());
					}

				}

				tx.commit();
				session.close();

				break;
			}

			case 3: {
				System.out.println();
			    System.out.println("___All authors and their biographies___");
			    
			    Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				
				String a = "from Author ";
				Query query = session.createQuery(a, Author.class);
				List<Author> list = query.getResultList();

				for (Author u : list) {
					String name = u.getName();
					String email = u.getEmail();
					int d = u.getId();
    
					String b = "from Biography b where b.id =:id";
					Query q = session.createQuery(b, Biography.class);
					q.setParameter("id", d);
					List<Biography> l = q.getResultList();

					for (Biography c : l) {
						System.out.println("____Author Details ___");
						System.out.println();
						System.out.println("ID : " + d);
						System.out.println("Name : " + name);
						System.out.println("Email : " + email);
						System.out.println();
						System.out.println("___Biography___");
						System.out.println();
						System.out.println("Id : " + d);
						System.out.println("Description of the author      : " + c.getBioText());
						System.out.println("List of awards or achievements : " + c.getAwards());
						System.out.println();
					}

				}

				tx.commit();
				session.close();
				
				
				break;
			}

			case 4: {
				
				 System.out.println("__Enter the Author Detail for Updation __");
				 System.out.print("Enter the Author Id : ");
				 int d = Integer.parseInt(sc.nextLine());
				 
				 System.out.println();
				 System.out.println("What You want : 1.Update Author Name , 2.Update Author Email ");
				 System.out.print("Enter Your Choice : ");
				 int select = Integer.parseInt(sc.nextLine());
				 
				 System.out.println();
				 switch(select) {
				 case 1 :{
					 System.out.print("Enter the New Author Name : ");
					 String name = sc.nextLine();
					 
					 Session session = sessionfactory.openSession();
					 Transaction tx = session.beginTransaction();
					 
					 String q = "Update Author a set a.name =:name where a.id =:id";
					 Query query =(Query)session.createMutationQuery(q);
					 query.setParameter("name", name);
					 query.setParameter("id", d);
					 int y = query.executeUpdate();
					 System.out.println();
					 if(y>0) {
						 System.out.println("Author Name Update Successfully !");
					 }
					 else {
						 System.out.println(" Record Not Found ! ");
					 }
					 
					 tx.commit();
					 session.close();
					 break;
				 }
				 
				 case 2:{
					 System.out.print("Enter the New Author Email : ");
					 String email = sc.nextLine();
					 
					 Session session = sessionfactory.openSession();
					 Transaction tx = session.beginTransaction();
					 
					 String q = "Update Author a set a.email =:name where a.id =:id";
					 Query query =(Query)session.createMutationQuery(q);
					 query.setParameter("name", email);
					 query.setParameter("id", d);
					 int y = query.executeUpdate();
					 System.out.println();
					 if(y>0) {
						 System.out.println("Author Email Update Successfully !");
					 }
					 else {
						 System.out.println(" Record Not Found ! ");
					 }
					 
					 tx.commit();
					 session.close();
					 break;
				 }
				 
				 default:
					 System.out.println(" Invalid choice! Please try again.");
				 }
				 
				break;
			}

			case 5: {
				 System.out.println("__Enter the Biography Detail for Updation __");
				 System.out.print("Enter the Biography Id : ");
				 int d = Integer.parseInt(sc.nextLine());
				 
				 System.out.println();
				 System.out.println("What You want : 1.Update Biography Bio , 2.Biography Awards ");
				 System.out.print("Enter Your Choice : ");
				 int select = Integer.parseInt(sc.nextLine());
				 
				 System.out.println();
				 switch(select) {
				 case 1 :{
					 System.out.print("Enter the New Biography Bio : ");
					 String bio = sc.nextLine();
					 
					 Session session = sessionfactory.openSession();
					 Transaction tx = session.beginTransaction();
					 
					 String q = "Update Biography b set b.bioText =:bio where b.id =:id";
					 Query query =(Query)session.createMutationQuery(q);
					 query.setParameter("bio", bio);
					 query.setParameter("id", d);
					 int y = query.executeUpdate();
					 System.out.println();
					 if(y>0) {
						 System.out.println("Biography Bio Update Successfully !");
					 }
					 else {
						 System.out.println(" Record Not Found ! ");
					 }
					 
					 tx.commit();
					 session.close();
					 break;
				 }
				 
				 case 2:{
					 System.out.print("Enter the New Biography Awards  : ");
					 String awards = sc.nextLine();
					 
					 Session session = sessionfactory.openSession();
					 Transaction tx = session.beginTransaction();
					 
					 String q = "Update Biography b set b.awards =:awards where b.id =:id";
					 Query query =(Query)session.createMutationQuery(q);
					 query.setParameter("awards", awards);
					 query.setParameter("id", d);
					 int y = query.executeUpdate();
					 System.out.println();
					 if(y>0) {
						 System.out.println("Biography Awards Update Successfully !");
					 }
					 else {
						 System.out.println(" Record Not Found ! ");
					 }
					 
					 tx.commit();
					 session.close();
					 break;
				 }
				 
				 default:
					 System.out.println(" Invalid choice! Please try again.");
				 }
				 
				break;
			}

			case 6: {
			    System.out.println("Enter the Detail for Remove an author from the System ");
			    System.out.print("Enter the Author ID : ");
			    int ed = Integer.parseInt(sc.nextLine());

			    Session session = sessionfactory.openSession();
			    Transaction tx = session.beginTransaction();

			    Author author = session.get(Author.class, ed);

			    if (author != null) {
			        session.remove(author);  
			        System.out.println("Author and Biography deleted successfully!");
			    } else {
			        System.out.println("Record Not Found!");
			    }

			    tx.commit();
			    session.close();
			    break;
			}


			case 7: {
				x = 1;
				System.out.println("Exit.....");
				break;
			}

			}

			if (x == 1) {
				break;
			}
		}

	}
}

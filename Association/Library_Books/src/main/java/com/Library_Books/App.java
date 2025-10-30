package com.Library_Books;

import java.util.ArrayList;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.query.Query;





/**
 Library ↔ Books (One-to-Many Bidirectional Association)
Scenario

A Library can have many Books.
Each Book belongs to exactly one Library.

You need to implement CRUD operations and HQL queries using Hibernate.

🔹 Assignment Questions
CRUD Operations

Add Library with Books

Create a library (e.g., "City Library") and add multiple books under it.

Saving the library should also save the books (cascade).

Add Book to an Existing Library

Add a new book and assign it to an existing library by library ID.

View All Libraries with Books
Example output:

Library: City Library | Location: Delhi
   -> Book: "Java Basics" | Author: Ramesh | Price: 450
   -> Book: "Hibernate in Action" | Author: Sita | Price: 600


Update Book Price by Book ID

Modify the price of a book.

Update Library Name by Library ID

Change the name of a library.

Delete Book by ID

Remove one book without affecting the library.

Delete Library by ID

Deleting a library should also delete all its books (cascade).

HQL Query Requirements

Find All Books by Library Name

Input: Library name → Output: list of books in that library.

Find Library of a Book by Book Title

Input: Book title → Output: library details.

List Books with Price Greater than X

Display books across all libraries with price > given amount.

List Libraries Having More than N Books

Use HQL to count books in each library and show only those with more than N.

🔹 Entities

Library (One)

libraryId (Primary Key, Integer)

libraryName (String)

location (String)

books (List of Book objects – One-to-Many mapping)

Book (Many)

bookId (Primary Key, Integer)

title (String)

author (String)

price (Double)

library (Reference to Library – Many-to-One mapping)

🔹 Suggested Menu Options

Add Library with Books

Add Book to Library

View All Libraries and Books

Update Book Price

Update Library Name

Delete Book

Delete Library

Find Books by Library (HQL)

Find Library by Book Title (HQL)

List Books with Price > given amount (HQL)

List Libraries with more than N books (HQL)

Exit


 */
public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc = new Scanner(System.in);
		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
		SessionFactory sessionfactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		while (true) {
			System.out.println();
			System.out.println("Library ↔ Books");
			System.out.println();
			System.out.println("===== Suggested Menu Options =====");
			System.out.println();
			System.out.println("1. Add Library with Books");
			System.out.println("2. Add Book to Library");
			System.out.println("3. View All Libraries and Books");
			System.out.println("4. Update Book Price");
			System.out.println("5. Update Library Name");
			System.out.println("6. Delete Book");
			System.out.println("7. Delete Library");
			System.out.println("8. Find Books by Library");
			System.out.println("9. Find Library by Book Title");
			System.out.println("10.List Books with Price > given amount");
			System.out.println("11.List Libraries with more than N books");
			System.out.println("0. Exit");
			System.out.println();
			System.out.print("Enter choice: ");
			int choice = Integer.parseInt(sc.nextLine());

			int x = 0;

			switch (choice) {
			case 1: {
				System.out.println();
				System.out.println("_____Fill the Library - Books Details_____");
				System.out.print("Library Id     : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.print("Library Name              : ");
				String name = sc.nextLine();

				System.out.print("Library Location          : ");
				String location = sc.nextLine();

				System.out.print("Enter the Number of Book : ");
				int num = Integer.parseInt(sc.nextLine());

				Library libray = new Library();
				libray.setLibrary_id(id);
				libray.setLibrary_name(name);
				libray.setLocation(location);
				
				List<Book> list = new ArrayList<>();
				for (int i = 0; i < num; i++) {
					System.out.println();

					System.out.print("Book Id     : ");
					int ed = Integer.parseInt(sc.nextLine());

					System.out.print("Book Title  : ");
					String title = sc.nextLine();

					System.out.print("Book Author : ");
					String author = sc.nextLine();

					System.out.print("Book Price  : ");
					double price = Double.parseDouble(sc.nextLine());

					Book book = new Book();
					book.setBook_id(ed);
                    book.setTitle(title);
                    book.setAuthor(author);
                    book.setPrice(price);
                    book.setLibrary(libray);
					list.add(book);
					System.out.println();
				}
				libray.setBook(list);

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				session.persist(libray);

				tx.commit();
				session.close();

				break;
			}

			case 2: {
				System.out.print("Enter the Library Id  : ");
				int id = Integer.parseInt(sc.nextLine());

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				Library lib = session.get(Library.class, id);
				System.out.print("Enter the Number of Book  : ");

				int num = Integer.parseInt(sc.nextLine());
				if (lib != null) {

					List<Book> list = new ArrayList<>();
					for (int i = 0; i < num; i++) {
						System.out.println();
						System.out.print("Book Id           : ");
						int ed = Integer.parseInt(sc.nextLine());

						System.out.print("Book Title         : ");
						String titles = sc.nextLine();

						System.out.print("Book Author        : ");
						String authors = sc.nextLine();

						System.out.print("Book Price         : ");
						double prices = Double.parseDouble(sc.nextLine());

						Book book = new Book();
						book.setBook_id(ed);
						book.setTitle(titles);
						book.setAuthor(authors);
						book.setPrice(prices);
						book.setLibrary(lib);
						list.add(book);
						System.out.println();
					}
					lib.setBook(list);
					System.out.println("Book Added Successfully .......");

				} else {
					System.out.println("Invalid Library Id !!");
				}

				tx.commit();
				session.close();
				break;
			}

			case 3: {
				System.out.println();
				System.out.println("_____Library - Books Details_____");
				System.out.println();

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				String q = "from Library";
				Query query = session.createQuery(q, Library.class);
				List<Library> librarye = query.getResultList();
				for (Library d : librarye) {
					System.out.println();
					System.out.print("|    Library Id        : " + d.getLibrary_id());
					System.out.print("|    Library Name      : " + d.getLibrary_name());
					System.out.print("|    Library Location  : " + d.getLocation());
					System.out.println();
					System.out.println("---Book Details---");
					List<Book> books = d.getBook();
					for (Book a : books) {
						System.out.println();
						System.out.println("Book Id           : " + a.getBook_id());

						System.out.println("Book Title        : " + a.getTitle());

						System.out.println("Book Author       : " + a.getAuthor());

						System.out.println("Book Price        : " + a.getPrice());
						System.out.println();
					}
				}

				tx.commit();
				session.close();


				break;
			}

			case 4: {
				System.out.print("Enter the Book Id  : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.print("Enter the New Book Price   : ");
				double amunt = Double.parseDouble(sc.nextLine());

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				Book bok = session.get(Book.class, id);
				if (bok != null) {
					bok.setPrice(amunt);;
					session.merge(bok);
					System.out.println(" Price Updated Successfully !");
				} else {
					System.out.println("Invalid Book Id !");
				}
				tx.commit();
				session.close();
				break;
			}

			case 5: {
				System.out.print("Enter the Library Id        : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.print("Enter the New Library Name   : ");
				String libe = sc.nextLine();

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				Library lab = session.get(Library.class, id);
				if (lab != null) {
					lab.setLibrary_name(libe);
					session.merge(lab);
					System.out.println(" Name Updated Successfully !");
				} else {
					System.out.println("Invalid Library Id !");
				}
				tx.commit();
				session.close();

				break;
			}

			case 6: {
				System.out.print("Enter the Book Id      : ");
				int id = Integer.parseInt(sc.nextLine());

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				Book bok = session.get(Book.class, id);
				if (bok!= null) {
					session.remove(bok);
					System.out.println(" Book Deleted Successfully !");
				} else {
					System.out.println("Invalid Book Id !");
				}
				tx.commit();
				session.close();
			    
				break;
			}

			case 7: {

				System.out.print("Enter the Library Id      : ");
				int id = Integer.parseInt(sc.nextLine());

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				Library leb = session.get(Library.class, id);
				if (leb != null) {
					session.remove(leb);
					System.out.println(" Library Remove Successfully !");
				} else {
					System.out.println("Invalid Library Id !");
				}
				tx.commit();
				session.close();

				break;
			}

			case 8: {


				System.out.print("Enter the Library Name : ");
				String d_name = sc.nextLine();

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				String q = "from Book e  where e.library.library_name =:name";
				Query query = session.createQuery(q,Book.class);
				query.setParameter("name", d_name);
				List<Book> book = query.getResultList();

				for (Book a : book) {
					System.out.println();
					System.out.println("Book Id            : " + a.getBook_id());

					System.out.println("Book Title         : " + a.getTitle());

					System.out.println("Book Author        : " + a.getAuthor());

					System.out.println("Book Price         : " + a.getPrice());
					System.out.println();
				}

				tx.commit();
				session.close();

				break;
			}

			case 9: {
				
				System.out.print("Enter the Book  Title : ");
				String d_name = sc.nextLine();

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				String q = "select  e.library from Book e  where e.title =:name";
				Query query = session.createQuery(q, Library.class);
				query.setParameter("name", d_name);
				Library emp = (Library) query.getSingleResult();
				System.out.println();
				System.out.print("|    Library Id        : " + emp.getLibrary_id());
				System.out.print("|    Library Name      : " + emp.getLibrary_name());
				System.out.print("|    Library Location  : " + emp.getLocation());
				System.out.println();

				tx.commit();
				session.close();

				break;
			}

			case 10: {


				System.out.print("Enter the Price : ");
				double amoun = Double.parseDouble(sc.nextLine());
				
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				
				String q = "from Book e  where e.price > :salary";
				Query query = session.createQuery(q,Book.class);
				query.setParameter("salary", amoun);
				List<Book> Book = query.getResultList();

				for (Book a : Book) {
					System.out.println();
					System.out.println("Book Id        : " + a.getBook_id());

					System.out.println("Book Title     : " + a.getTitle());

					System.out.println("Book Author    : " + a.getAuthor());

					System.out.println("Book Price     : " + a.getPrice());
					System.out.println();
				}

				tx.commit();
				session.close();
			

				break;
			}

			case 11: {

				System.out.print("Enter N (minimum number of Books): ");
                int n = Integer.parseInt(sc.nextLine());

                Session session = sessionfactory.openSession();
                Transaction tx = session.beginTransaction();

                // HQL using size() to count collection size
                String q = "select u from Library u where size(u.book) > :n";
                Query<Library> query = session.createQuery(q, Library.class);
                query.setParameter("n", n);
                List<Library> result = query.getResultList();

                if (result.isEmpty()) {
                    System.out.println("No Library found with more than " + n + " Books.");
                } else {
                    for (Library u : result) {
                        System.out.println();
                        System.out.println("Library Id       : " + u.getLibrary_id());
                        System.out.println("Library Name     : " + u.getLibrary_name());
                        System.out.println("Library Location : " + u.getLocation());
                        System.out.println("Number of Books  : " + (u. getBook() == null ? 0 : u. getBook().size()));
                        System.out.println();
                    }
                }

                tx.commit();
                session.close();
				break;
			}

			case 0: {
				System.out.println("Exit....");
				x = 1;
				break;
			}

			}

			if (x == 1) {
				break;
			}
		}
    }
}

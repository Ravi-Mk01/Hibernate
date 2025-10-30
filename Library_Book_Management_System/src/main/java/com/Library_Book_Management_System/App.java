
///*
// Assignment: Library Book Management System
//
//A library wants to manage its collection of books using Hibernate.
//You are required to create a menu-driven program that performs the following operations:
//
//Insert a new book into the system with the following attributes:
//
//bookId (int)
//
//title (String)
//
//author (String)
//
//genre (String)
//
//price (double)
//
//publishedYear (int)
//
//quantity (int)
//
//Fetch a book by its ID and display all its details.
//
//Update the quantity or price of a book based on user input.
//(For example, update quantity  when new copies arrive or price when revised.)
//
//Delete a book by its ID when it is no longer available.
//
// Make the application menu-driven, and ensure that all inputs (book details, ID for fetch/delete, updated values) are taken from the user.
//
//
// */
package com.Library_Book_Management_System;

import java.util.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StandardServiceRegistry registory = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();

		SessionFactory sessionfactory = new MetadataSources(registory).buildMetadata().buildSessionFactory();

		while (true) {
			System.out.println("1.Add Book ");
			System.out.println("2.Fetch/Delete");
			System.out.println("3.Updated Values");
			System.out.println("4.Exit..");
			System.out.print("Enter Your Choice : ");
			int choice = Integer.parseInt(sc.nextLine());
			int a = 0;

			switch (choice) {
			case 1:
				System.out.println("------Enter the Booki Details-----");
				System.out.print("Book Id : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.print("Book Tittle : ");
				String tittle = sc.nextLine();
				

				System.out.print("Book Author : "); 
				String author = sc.nextLine();


				System.out.print("Book Genre : ");
				String genre = sc.nextLine();
				

				System.out.print("Book Price : ");
				Double price = Double.parseDouble(sc.nextLine());

				System.out.print("Book Published Year : ");
				int pYear = Integer.parseInt(sc.nextLine());

				System.out.print("Book Quantity : ");
				int quantity = Integer.parseInt(sc.nextLine());

				Book book = new Book(id, tittle, author, genre, price, pYear, quantity);

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				session.persist(book);
				tx.commit();
				session.close();
				System.out.println("Book Addded Successfully!");

				break;

			case 2:

				while (true) {
					System.out.println("What you Want --");
					System.out.println("1.Fetch Book Details  ");
					System.out.println("2.Remove Book ");
					System.out.println("3.Exit");
					System.out.print("Enter Your Choice : ");
					int choices = Integer.parseInt(sc.nextLine());
					int x = 0;

					switch (choices) {
					case 1:
						System.out.print("Enter the Book Id For Book Details :");
						int ed = Integer.parseInt(sc.nextLine());
						Session session1 = sessionfactory.openSession();
						Book b = session1.get(Book.class, ed);
						System.out.println("_________Book Details _______");
						System.out.println(b);
						session1.close();

						break;

					case 2:
						System.out.print("Enter the Book Id For Remove Book :");
						int d = Integer.parseInt(sc.nextLine());
						Session session2 = sessionfactory.openSession();
						Transaction tx2 = session2.beginTransaction();
						Book bok = session2.get(Book.class, d);
						if (bok != null) {
							session2.remove(bok);
							tx2.commit();
							session2.close();
							System.out.println("Book Remove Successfully !");
						} else {
							System.out.println("Record Not Found !");
						}

						break;

					case 3:
						x = 1;
						System.out.println("Exit..");
						break;

					}
					if (x == 1) {
						break;
					}
				}
				

				break;

			case 3:

				while (true) {
					System.out.println("What you Want --");
					System.out.println("1.Update Book Quantity  ");
					System.out.println("2.Update Book Price ");
					System.out.println("3.Exit");
					System.out.print("Enter Your Choice : ");
					int choic = Integer.parseInt(sc.nextLine());
					int y = 0;

					switch (choic) {
					case 1:
						System.out.print("Enter the Book Id  :");
						int d = Integer.parseInt(sc.nextLine());

						System.out.print("Enter new quantity of Book : ");
						int quant = Integer.parseInt(sc.nextLine());

						Session session3 = sessionfactory.openSession();
						Transaction tx3 = session3.beginTransaction();
						Book b = session3.get(Book.class, d);

						if (b != null) {
							b.setQuantity(quant);
							session3.merge(b);
							System.out.println("Book Quantity Update Successfully ! ");
						} else {
							System.out.println("Record Not Found !!");
						}
						tx3.commit();
						session3.close();

						break;

					case 2:
						System.out.print("Enter the Book Id  :");
						int e = Integer.parseInt(sc.nextLine());

						System.out.print("Enter the New Book Price : ");
						double prices = Double.parseDouble(sc.nextLine());

						Session session4 = sessionfactory.openSession();
						Transaction tx4 = session4.beginTransaction();
						Book de = session4.get(Book.class, e);

						if (de != null) {
							de.setPrice(prices);
							session4.merge(de);
							System.out.println("Book Price Update Successfully ! ");

						} else {
							System.out.println("Record Not Found !");
						}
						tx4.commit();
						session4.close();

						break;

					case 3:
						y = 1;
						System.out.println("Exit..");
						break;

					}
					if (y == 1) {
						break;
					}
				}
				break;

			case 4:
				a = 1;
				System.out.println("Exit..");
				break;

			}
			if (a == 1) {
				break;
			}

		}
		
		sessionfactory.close();
	}
}

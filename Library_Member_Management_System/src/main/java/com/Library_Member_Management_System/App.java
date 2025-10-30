package com.Library_Member_Management_System;

///*
// Library Member Management System
//
//
//A library wants to maintain details of its members using Hibernate. Design a menu-driven application to perform the following operations:
//
//Insert a new member
//
//Attributes: memberId, name, email, phoneNumber, membershipType (e.g., Regular, Premium), joinDate.
//
//Data should be entered by the user.
//
//Fetch a member by ID
//
//Input: memberId
//
//Display the full details of the member.
//
//Update member details
//
//Allow updating either phoneNumber or membershipType of a member based on their memberId.
//
//Delete a member
//
//Input: memberId
//
//Remove the member from the system if they exist.
//
// */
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
			System.out.println("1.Insert a New Members Details ");
			System.out.println("2.Fetch Member Details By Id ");
			System.out.println("3.Update Member Details ");
			System.out.println("4.Delete Member By Id ");
			System.out.println("5.Exit ");
			System.out.print("Enter Your Choice : ");
			int choice = Integer.parseInt(sc.nextLine());
			int a = 0;

			switch (choice) {
			case 1:
				System.out.println("------Enter the New Member Details-----");
				System.out.print(" Id : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.print(" Name : ");
				String name = sc.nextLine();

				System.out.print("Email : ");
				String email = sc.nextLine();

				System.out.print("Phone Number : ");
				String pNumber = sc.nextLine();

				System.out.print("Member Ship Type : ");
				String msType = sc.nextLine();

				System.out.print("Join Date : ");
				String jDate = sc.nextLine();

				Members mem = new Members(id, name, email, pNumber, msType, jDate);

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				session.persist(mem);
				tx.commit();
				session.close();
				System.out.println("Book Addded Successfully!");

				break;

			case 2:

				System.out.print("Enter the Member Id For Details :");
				int ed = Integer.parseInt(sc.nextLine());
				Session session1 = sessionfactory.openSession();
				Members b = session1.get(Members.class, ed);
				System.out.println("_________Member Details _______");
				System.out.println(b);
				session1.close();

				break;

			case 3:

				while (true) {
					System.out.println("What you Want --");
					System.out.println("1.Update Phone Number  ");
					System.out.println("2.Update MemberShip Type ");
					System.out.println("3.Exit");
					System.out.print("Enter Your Choice : ");
					int choic = Integer.parseInt(sc.nextLine());
					int y = 0;

					switch (choic) {
					case 1:
						System.out.print("Enter the Member Id  :");
						int d = Integer.parseInt(sc.nextLine());

						System.out.print("Enter new Phone Number of Member: ");
						String phone = sc.nextLine();

						Session session3 = sessionfactory.openSession();
						Transaction tx3 = session3.beginTransaction();
						Members me = session3.get(Members.class, d);

						if (me != null) {
							me.setPhoneNumber(phone);
							session3.merge(me);
							System.out.println("Phone Number Update Successfully ! ");
						} else {
							System.out.println("Record Not Found !!");
						}
						tx3.commit();
						session3.close();

						break;

					case 2:
						System.out.print("Enter the Member Id  :");
						int e = Integer.parseInt(sc.nextLine());

						System.out.print("Enter the MemberShip Type : ");
						String mship = sc.nextLine();

						Session session4 = sessionfactory.openSession();
						Transaction tx4 = session4.beginTransaction();
						Members de = session4.get(Members.class, e);

						if (de != null) {
							de.setMemberShipType(mship);
							session4.merge(de);
							System.out.println(" Update Successfully ! ");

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
				System.out.print("Enter the Member Id For Remove  :");
				int d = Integer.parseInt(sc.nextLine());
				Session session2 = sessionfactory.openSession();
				Transaction tx2 = session2.beginTransaction();
				Members bok = session2.get(Members.class, d);
				if (bok != null) {
					session2.remove(bok);
					tx2.commit();
					session2.close();
					System.out.println("Member Remove Successfully !");
				} else {
					System.out.println("Record Not Found !");
				}

				break;

			case 5:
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

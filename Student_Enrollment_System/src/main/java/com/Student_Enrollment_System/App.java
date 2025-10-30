package com.Student_Enrollment_System;

/*
1.
Assignment Question: Student Enrollment System
Scenario:

A university wants to build a simple application to manage student enrollments using Hibernate. The system should ensure that each student has a unique roll number and that mandatory details like name and course are always provided.

Requirements
Entity Class: Student

Fields:

id (int, primary key)

rollNumber (String) → must be unique

name (String) → cannot be null

course (String) → cannot be null

email (String) → must be unique

yearOfStudy (int)

Operations (Menu Driven, read data from user):

Insert a new Student

Read details (rollNumber, name, course, email, yearOfStudy) from the user and insert into the database.

Ensure that rollNumber and email are unique, and name/course are not null.

Fetch Student by Roll Number

Ask user for rollNumber, retrieve student details, and display them.

Update Student’s Year of Study

Ask user for rollNumber and new year of study, then update the record.

Delete Student by Roll Number

Ask user for rollNumber and delete that student from the database.

Exit

Close the program.


*/

import java.util.*;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.query.Query;

public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                .configure("hibernate.cfg.xml") // ya sirf .configure()
                .build();

		SessionFactory sessionfactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		while (true) {
			System.out.println(" 1. Add  new Student");
			System.out.println(" 2. Fetch Student by Roll Number");
			System.out.println(" 3. Update Student’s Year of Study");
			System.out.println(" 4. Delete Student by Roll Number ");
			System.out.println(" 5. Exit .. ");
			System.out.print("Enter Your Choice : ");
			int choice = Integer.parseInt(sc.nextLine());
			int a = 0;
			if (choice < 1 && choice < 5) {
				System.out.println("Invalid Choice !!!");
			} else {

				switch (choice) {
				case 1:
					System.out.println("------Enter the Student Details-----");
					System.out.print(" Roll NO : ");
					String roll = sc.nextLine();

					System.out.print(" Name : ");
					String name = sc.nextLine();

					System.out.print(" Course : ");
					String Course = sc.nextLine();

					System.out.print(" Email : ");
					String email = sc.nextLine();

					System.out.print(" Year of Study  : ");
					int yearOfst = Integer.parseInt(sc.nextLine());

					Student stu = new Student();
					stu.setRollNo(roll);
					stu.setName(name);
					stu.setCourse(Course);
					stu.setEmail(email);
					stu.setYearOfStudy(yearOfst);

					Session session = sessionfactory.openSession();
					Transaction tx = session.beginTransaction();
					session.persist(stu);
					tx.commit();
					session.close();
					System.out.println("Student Addded Successfully!");

					break;

				case 2:

					System.out.print("Enter the Student Roll NO : ");
					String ro = sc.nextLine();

					Session session1 = sessionfactory.openSession();
					Transaction tx1 = session1.beginTransaction();

					Query<Student> query = session1.createQuery("FROM Student WHERE RollNo = :roll", Student.class);
					query.setParameter("roll", ro);

					Student student = query.uniqueResult();

					tx1.commit();
					session1.close();
					System.out.println("___Student Detail___");
					System.out.println(student);

					break;
					
				case 3 :
					System.out.print("Enter the Student Roll NO : ");
					String rol = sc.nextLine();
					
					System.out.print("Enter the Student New Year of Study :");
					int year = Integer.parseInt(sc.nextLine());

					Session session2 = sessionfactory.openSession();
					Transaction tx2 = session2.beginTransaction();

					Query q = session2.createQuery("UPDATE Student SET yearOfStudy = :year WHERE RollNo = :rol");
					q.setParameter("year", year);
					q.setParameter("rol", rol);

					int rows = q.executeUpdate();
					System.out.println(rows + " Student record updated!");


			        tx2.commit();
			        session2.close();
					
					break;
					
				case 4:
					
					System.out.print("Enter the Student Roll NO : ");
					String role = sc.nextLine();
					
					Session session3 = sessionfactory.openSession();
					Transaction tx3 = session3.beginTransaction();
					
					Query qa = session3.createQuery("DELETE FROM Student WHERE RollNo = :rol");
					qa.setParameter("rol", role);

					int rowse = qa.executeUpdate();
					System.out.println(rowse + " Student record deleted!");


			        tx3.commit();
			        session3.close();
                    
			        break;
			        
				case 5 :
					a = 1;
					System.out.println("Exit ....");
					break;
				}

			}

			if (a == 1) {
				break;
			}
		}

		sessionfactory.close();

	}
}

package com.University_Students;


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
 * 
 * University ↔ Students (One-to-Many Bidirectional Association)
 * 
 * 
 * A University can have many Students. Each Student belongs to exactly one
 * University.
 * 
 * You need to implement CRUD operations and HQL queries using Hibernate.
 * 
 * 🔹 Assignment Questions CRUD Operations
 * 
 * Add University with Students
 * 
 * Create a university (e.g., "Delhi University") and add multiple students
 * under it.
 * 
 * Saving the university should also save the students (cascade).
 * 
 * Add Student to an Existing University
 * 
 * Add a new student and assign them to an existing university by university ID.
 * 
 * View All Universities with Students Example output:
 * 
 * University: Delhi University | Location: Delhi -> Student: Arjun | Course:
 * B.Tech | GPA: 8.5 -> Student: Priya | Course: MBA | GPA: 9.0
 * 
 * 
 * Update Student GPA by Student ID
 * 
 * Modify the GPA of a student.
 * 
 * Update University Name by University ID
 * 
 * Change the name of a university.
 * 
 * Delete Student by ID
 * 
 * Remove one student without affecting the university.
 * 
 * Delete University by ID
 * 
 * Deleting a university should also delete all its students (cascade).
 * 
 * HQL Query Requirements
 * 
 * Find All Students by University Name
 * 
 * Input: University name → Output: list of students in that university.
 * 
 * Find University of a Student by Student Name
 * 
 * Input: Student name → Output: university details.
 * 
 * List Students with GPA Greater than X
 * 
 * Display students across all universities with GPA > given value.
 * 
 * List Universities Having More than N Students
 * 
 * Use HQL to count students in each university and show only those with more
 * than N.
 * 
 * 🔹 Entities
 * 
 * University (One)
 * 
 * univId (Primary Key, Integer)
 * 
 * univName (String)
 * 
 * location (String)
 * 
 * students (List of Student objects – One-to-Many mapping)
 * 
 * Student (Many)
 * 
 * studentId (Primary Key, Integer)
 * 
 * name (String)
 * 
 * (String)
 * 
 * gpa (Double)
 * 
 * university (Reference to University – Many-to-One mapping)
 * 
 * 🔹 Suggested Menu Options
 * 
 * Add University with Students
 * 
 * Add Student to University
 * 
 * View All Universities and Students
 * 
 * Update Student GPA
 * 
 * Update University Name
 * 
 * Delete Student
 * 
 * Delete University
 * 
 * Find Students by University (HQL)
 * 
 * Find University by Student Name (HQL)
 * 
 * List Students with GPA > given amount (HQL)
 * 
 * List Universities with more than N students (HQL)
 * 
 * Exit
 */
public class App {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
		SessionFactory sessionfactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		while (true) {
			System.out.println();
			System.out.println("University ↔ Students");
			System.out.println();
			System.out.println("===== Suggested Menu Options =====");
			System.out.println();
			System.out.println("1. Add University with Students");
			System.out.println("2. Add Student to University");
			System.out.println("3. View All Universities and Students");
			System.out.println("4. Update Student GPA");
			System.out.println("5. Update University Name");
			System.out.println("6. Delete Student");
			System.out.println("7. Delete University");
			System.out.println("8. Find Students by University");
			System.out.println("9. Find University by Student Name");
			System.out.println("10.List Students with GPA > given GPA");
			System.out.println("11.List Universities with more than N students");
			System.out.println("0. Exit");
			System.out.println();
			System.out.print("Enter choice: ");
			int choice = Integer.parseInt(sc.nextLine());

			int x = 0;

			switch (choice) {
			case 1: {
				System.out.println();
				System.out.println("_____Fill the University - Students_____");
				System.out.print("University Id        : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.print("University Name      : ");
				String name = sc.nextLine();

				System.out.print("University Location  : ");
				String location = sc.nextLine();

				System.out.print("Enter the Number of Student : ");
				int num = Integer.parseInt(sc.nextLine());

				University uni = new University();
				uni.setUnivid(id);
				uni.setUnivName(name);
				uni.setUnivlocation(location);
				
				List<Student> list = new ArrayList <>();
				for (int i = 0; i < num; i++) {
					System.out.println();

					System.out.print("Student Id     : ");
					int ed = Integer.parseInt(sc.nextLine());

					System.out.print("Student Name   : ");
					String names = sc.nextLine();

					System.out.print("Student Course : ");
					String couse = sc.nextLine();

					System.out.print("Student GPA    : ");
					double gpa = Double.parseDouble(sc.nextLine());

					Student s = new Student();
					s.setStudentId(ed);
					s.setName(names);
					s.setCourse(couse);
					s.setGpa(gpa);
					s.setUni(uni);
					list.add(s);
					System.out.println();
				}
				uni.setStudent(list);

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				session.persist(uni);

				tx.commit();
				session.close();

				break;
			}

			case 2: {
				System.out.print("Enter the University Id   : ");
				int id = Integer.parseInt(sc.nextLine());

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				University lib = session.get(University.class, id);
				System.out.print("Enter the Number of Student : ");

				int num = Integer.parseInt(sc.nextLine());
				if (lib != null) {

					List<Student> list = new ArrayList<>();
					for (int i = 0; i < num; i++) {
						System.out.println();
						System.out.print("Student Id           : ");
						int ed = Integer.parseInt(sc.nextLine());

						System.out.print("Student Name         : ");
						String nam = sc.nextLine();

						System.out.print("Student Course       : ");
						String corse = sc.nextLine();

						System.out.print("Student GPA          : ");
						double gpa = Double.parseDouble(sc.nextLine());

                       Student s = new Student();
						s.setStudentId(ed);
						s.setName(nam);
						s.setCourse(corse);
						s.setGpa(gpa);
						s.setUni(lib);
						list.add(s);
						System.out.println();
					}
					lib.setStudent(list);
					System.out.println("Student Added Successfully .......");

				} else {
					System.out.println("Invalid University Id !!");
				}

				tx.commit();
				session.close();
				break;
			}

			case 3: {
				System.out.println();
				System.out.println("_____ University - Students _____");
				System.out.println();

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				String q = "from University";
				Query query = session.createQuery(q, University.class);
				List<University> uni = query.getResultList();
				for (University d : uni) {
					System.out.println();
					System.out.print("|    University Id        : " + d.getUnivid());
					System.out.print("|    University Name      : " + d.getUnivName());
					System.out.print("|    University Location  : " + d.getUnivlocation());
					System.out.println();
					System.out.println("---Student Details---");
					List<Student> St = d.getStudent();
					for (Student m : St) {
						System.out.println();
						System.out.println("Student Id     : " + m.getStudentId());

						System.out.println("Student Name   : " + m.getName());

						System.out.println("Book Author    : " + m.getCourse());

						System.out.println("Book Price     : " + m.getGpa());
						System.out.println();
						

					}
				}

				tx.commit();
				session.close();


				break;
			}

			case 4: {
				System.out.print("Enter the Student Id  : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.print("Enter the New Student GPA   : ");
				double gp = Double.parseDouble(sc.nextLine());

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				Student s = session.get(Student.class, id);
				if (s != null) {
					s.setGpa(gp);
					session.merge(s);
					System.out.println(" GPA Updated Successfully !");
				} else {
					System.out.println("Invalid Student Id !");
				}
				tx.commit();
				session.close();
				break;
			}

			case 5: {
				System.out.print("Enter the University Id        : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.print("Enter the New University Name   : ");
				String uname = sc.nextLine();

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				University uni = session.get(University.class, id);
				if (uni != null) {
					uni.setUnivName(uname);
					session.merge(uni);
					System.out.println(" Name Updated Successfully !");
				} else {
					System.out.println("Invalid University Id !");
				}
				tx.commit();
				session.close();

				break;
			}

			case 6: {
				System.out.print("Enter the Student Id      : ");
				int id = Integer.parseInt(sc.nextLine());

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				Student k = session.get(Student.class, id);
				if (k!= null) {
					session.remove(k);
					System.out.println(" Student Deleted Successfully !");
				} else {
					System.out.println("Invalid Student Id !");
				}
				tx.commit();
				session.close();
			    
				break;
			}

			case 7: {

				System.out.print("Enter the University  Id      : ");
				int id = Integer.parseInt(sc.nextLine());

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				University leb = session.get(University.class, id);
				if (leb != null) {
					session.remove(leb);
					System.out.println(" University Remove Successfully !");
				} else {
					System.out.println("Invalid University Id !");
				}
				tx.commit();
				session.close();

				break;
			}

			case 8: {


				System.out.print("Enter the University Name : ");
				String d_name = sc.nextLine();

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				String q = "from Student e  where e.uni.univName =:name";
				Query query = session.createQuery(q,Student.class);
				query.setParameter("name", d_name);
				List<Student> li = query.getResultList();

				for (Student a : li) {
					System.out.println();
					System.out.println("Student Id         : " + a.getStudentId());

					System.out.println("Student Name       : " + a.getName());

					System.out.println("Student Course     : " + a.getCourse());

					System.out.println("Student GPA        : " + a.getGpa());
					System.out.println();
				}

				tx.commit();
				session.close();

				break;
			}

			case 9: {
				
				System.out.print("Enter the Student Name : ");
                String d_name = sc.nextLine();

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				String q = "select  e.uni from Student e  where e.name =:n";
				Query query = session.createQuery(q, University.class);
				query.setParameter("n", d_name);
				University emp = (University) query.getSingleResult();
				System.out.println();
				System.out.print("|    Library Id        : " + emp.getUnivid());
				System.out.print("|    Library Name      : " + emp.getUnivName());
				System.out.print("|    Library Location  : " + emp.getUnivlocation());
				System.out.println();

                

				tx.commit();
				session.close();

				break;
			}

			case 10: {


				System.out.print("Enter the GPA : ");
				double amoun = Double.parseDouble(sc.nextLine());
				
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				
				String q = "from Student e  where e.gpa > :salary";
				Query query = session.createQuery(q,Student.class);
				query.setParameter("salary", amoun);
				List<Student> Book = query.getResultList();

				for (Student a : Book) {
					System.out.println();
					System.out.println("Student Id      : " + a.getStudentId());

					System.out.println("Student Name    : " + a.getName());

					System.out.println("Student Course  : " + a.getCourse());

					System.out.println("Student GPA     : " + a.getGpa());
					System.out.println();
				}

				tx.commit();
				session.close();
			

				break;
			}

			case 11: {
				System.out.print("Enter N (minimum number of students): ");
                int n = Integer.parseInt(sc.nextLine());

                Session session = sessionfactory.openSession();
                Transaction tx = session.beginTransaction();

                // HQL using size() to count collection size
                String q = "select u from University u where size(u.student) > :n";
                Query<University> query = session.createQuery(q, University.class);
                query.setParameter("n", n);
                List<University> result = query.getResultList();

                if (result.isEmpty()) {
                    System.out.println("No universities found with more than " + n + " students.");
                } else {
                    for (University u : result) {
                        System.out.println();
                        System.out.println("University Id       : " + u.getUnivid());
                        System.out.println("University Name     : " + u.getUnivName());
                        System.out.println("University Location : " + u.getUnivlocation());
                        System.out.println("Number of students  : " + (u.getStudent() == null ? 0 : u.getStudent().size()));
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

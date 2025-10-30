package com.Students_Course;

import java.util.ArrayList;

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

/**
 * 1.
 * 
 * Students ↔ Courses (Many-to-Many Association) Scenario
 * 
 * A Student can enroll in multiple Courses.
 * 
 * A Course can have multiple Students.
 * 
 * Relationship is Many-to-Many (Bidirectional).
 * 
 * You need to implement full CRUD operations and HQL queries.
 * 
 * 🔹 Assignment Questions CRUD Operations
 * 
 * Add Student with Courses
 * 
 * Create a new student and assign them to multiple courses.
 * 
 * Saving the student should also save course mappings.
 * 
 * Add Course with Students
 * 
 * Create a new course and enroll multiple students into it.
 * 
 * Enroll an Existing Student into a Course
 * 
 * Given student ID & course ID → link them (update association).
 *  
 * View All Students with Their Courses
 * 
 * 
 * View All Courses with Their Students
 * 
 * 
 * Update Course Name by Course ID
 * 
 * Change the name of a course.
 * 
 * Update Student Details by Student ID
 * 
 * Modify student name/age.
 * 
 */
public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
		SessionFactory sessionfactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		System.out.println();
		while (true) {
			System.out.println();
			System.out.println("Students ↔ Courses");
			System.out.println();
			System.out.println("===== Suggested Menu Options =====");
			System.out.println();
			System.out.println("1. Add Student with Courses");
			System.out.println("2. Add Course with Students");
			System.out.println("3. Enroll an Existing Student into a Course");
			System.out.println("4. View All Students with Their Courses");
			System.out.println("5. View All Courses with Their Students");
			System.out.println("6. Update Course Name by Course ID");
			System.out.println("7. Change the name of a course");
			System.out.println("8. Update Student Details by Student ID");
			System.out.println("0. Exit");
			System.out.println();
			System.out.print("Enter choice: ");
			int choice = Integer.parseInt(sc.nextLine());

			int x = 0;

			switch (choice) {
			case 1: {
				System.out.println("_____Fill the Students - Courses Details_____");
				System.out.println();

				List<Student> Students = new ArrayList<>();

				System.out.print("Student ID   : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.print("Student Name :");
				String name = sc.nextLine();

				System.out.print("Student Age  : ");
				int age = Integer.parseInt(sc.nextLine());

				Student s = new Student();
				s.setStudent_id(id);
				s.setName(name);
				s.setAge(age);
				Students.add(s);

				List<courses> course = new ArrayList<>();

				System.out.print("Enter the Numer of Courses : ");
				int number = Integer.parseInt(sc.nextLine());

				for (int j = 0; j < number; j++) {
					System.out.print("Course Id   : ");
					int ed = Integer.parseInt(sc.nextLine());

					System.out.print("Course Name : ");
					String nam = sc.nextLine();

					courses c = new courses();
					c.setCourse_id(ed);
					c.setName(name);
					c.setStudent(Students);
					course.add(c);
				}

				s.setCourse(course);

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				session.persist(s);
				tx.commit();
				session.close();

				break;
			}

			case 2: {
				System.out.println("_____Fill the Students - Courses Details_____");
				System.out.println();

				List<courses> course = new ArrayList<>();

				System.out.print("Course ID   : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.print("Course Name :");
				String name = sc.nextLine();

				courses c = new courses();
				c.setCourse_id(id);
				c.setName(name);

				List<Student> students = new ArrayList<>();

				System.out.print("Enter the Numer of Student : ");
				int number = Integer.parseInt(sc.nextLine());

				for (int j = 0; j < number; j++) {
					System.out.print("Student Id   : ");
					int ed = Integer.parseInt(sc.nextLine());

					System.out.print("Student Name : ");
					String nam = sc.nextLine();

					System.out.print("Student Age  : ");
					int age = Integer.parseInt(sc.nextLine());

					Student s = new Student();
					s.setStudent_id(ed);
					s.setName(nam);
					s.setAge(age);
					s.setCourse(course);
					students.add(s);
				}

				c.setStudent(students);
				course.add(c);

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				session.persist(c);
				tx.commit();
				session.close();

				break;
			}

			case 3:{
				System.out.print("Enter the Student Id : ");
				int id = Integer.parseInt(sc.nextLine());
				
				System.out.print("Enter the Course Id  : ");
				int ed = Integer.parseInt(sc.nextLine());
				
				
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				Student s1 = session.get(Student.class, id);
				courses c1 = session.get(courses.class, ed);
				
				if(s1!=null && c1!=null) {
					s1.getCourse().add(c1);
					session.merge(c1);
					System.out.println("Student Added Successfully !");
				}
				else {
					System.out.println("Invalid Student/Course Id !!!");
				}
				break;
			}
			case 4: {
				System.out.println();
				System.out.println("____Student_Details_____");

				Session session = sessionfactory.openSession();

				String q = "from Student";
				Query query = session.createQuery(q, Student.class);
				List<Student> s = query.getResultList();
				for (Student a : s) {
					System.out.println("Student Id   : " + a.getStudent_id());
					System.out.println("Student Name : " + a.getName());
					System.out.println("Student Age  : " + a.getAge());
					System.out.println();
					System.out.println("______ Student-Course ______");
					List<courses> course = a.getCourse();
					for (courses v : course) {
						System.out.println("Course Id   : "+v.getCourse_id());
						System.out.println("Course Name : "+v.getName());
						System.out.println();
					}
                    System.out.println();
				}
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

/*
 QNO 1:


Hibernate Assignment – Student Course Registration (Single Table)
Entity: Student
Column	Type	Notes
id	Long (PK)	Auto-generated
name	String	Not null
email	String	Unique
age	Integer	
course	String	Example: "Java", "Python", "React"
status	String	Example: "ACTIVE", "DROPPED", "PASSED"
feesPaid	Double	Total fees paid by student
Assignment – Perform These 15 Operations

Insert at least 6 students with different courses, statuses, and fees.

Fetch all students and display them.

Fetch students enrolled in "Java" course (HQL).

Fetch students whose feesPaid > 10000 (HQL).

Update course of a student by ID.

Update status of students whose feesPaid < 5000 to "DROPPED" (HQL bulk update).

Sort students by feesPaid in descending order (HQL).

Count total students (HQL aggregate function).

Delete a student by ID.

Bulk delete students with status = "DROPPED" (HQL bulk delete).

Fetch students whose names start with 'A' (HQL LIKE).

Fetch students whose age is between 20 and 30 (HQL BETWEEN).

Fetch students enrolled in "Java" or "Python" (HQL IN clause).

Find the student with highest feesPaid (HQL MAX function).

Calculate average feesPaid per course (HQL GROUP BY + AVG).

 */
package com.Student_Course_Registration;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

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

		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();

		SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		System.out.println("===== Student Course Registration =====");

		while (true) {
			System.out.println("\nChoose an operation:");
			System.out.println("1. Insert at least 6 students");
			System.out.println("2. Fetch all students");
			System.out.println("3. Fetch students enrolled in Specifice course");
			System.out.println("4. Fetch students whose feesPaid Greater than a Specifice Amount");
			System.out.println("5. Update course of a student by ID");
			System.out.println("6. Update status of students whose feesPaid < 5000 to \"DROPPED\" ");
			System.out.println("7. Sort students by feesPaid in descending order ");
			System.out.println("8. Count total students");
			System.out.println("9.  Delete a student by ID.");
			System.out.println("10. Bulk delete students with status = \"DROPPED\" ");
			System.out.println("11. Fetch students whose names start with 'A'");
			System.out.println("12. Fetch students whose age is between 20 and 30");
			System.out.println("13. Fetch students enrolled in \"Java\" or \"Python\" ");
			System.out.println("14. Find the student with highest feesPaid");
			System.out.println("15. Calculate average feesPaid per course");
			System.out.println("16. Exit ");
			System.out.print("Enter your choice: ");

			int choice = Integer.parseInt(sc.nextLine());
			int x = 0;
			System.out.println();
			System.out.println();

			switch (choice) {
			case 1: {
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();

				System.out.print("Enter Student Name  : ");
				String name = sc.nextLine();

				System.out.print("Enter Student Email : ");
				String email = sc.nextLine();

				System.out.print("Enter Student Age   : ");
				int age = Integer.parseInt(sc.nextLine());

				System.out.print("Enter Student Course : ");
				String course = sc.nextLine();

				System.out.print("Enter Course Status   : ");
				String Status = sc.nextLine();

				System.out.print("Enter Totle Fees     : ");
				double fee = Double.parseDouble(sc.nextLine());

				Student st = new Student();
				st.setName(name);
				st.setEmail(email);
				st.setAge(age);
				st.setCourse(course);
				st.setStatus(Status);
				st.setTotalFees(fee);

				session.persist(st);

				tx.commit();
				session.close();
				System.out.println("Student inserted successfully!");
				System.out.println();
				System.out.println();
				break;
			}

			case 2: {
				Session session = sessionFactory.openSession();
				String q = "from Student";

				Query query = session.createQuery(q, Student.class);
				List<Student> list = query.getResultList();

				for (Student s1 : list) {
					System.out.println(s1);
				}

				session.close();
				System.out.println();
				System.out.println();
				break;
			}

			case 3: {
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();

				System.out.print("Enter Course : ");
				String c = sc.nextLine();

				String a = "from Student where course = :cs";
				Query q = session.createQuery(a, Student.class);
				q.setParameter("cs", c);

				List<Student> lis = q.getResultList();

				for (Student s1 : lis) {
					System.out.println(s1);
				}

				session.close();
				System.out.println();
				System.out.println();
				break;
			}

			case 4: {
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();

				System.out.print("Enter the Amount  : ");
				double amount = Double.parseDouble(sc.nextLine());

				String a = "from Student where totalFees > :ps";
				Query q = session.createQuery(a, Student.class);
				q.setParameter("ps", amount);

				List<Student> lis = q.getResultList();

				for (Student s1 : lis) {
					System.out.println(s1);
				}

				tx.commit();
				session.close();
				System.out.println();
				System.out.println();
				break;
			}

			case 5: {
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();

				System.out.print("Enter the Student ID : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.println("Enter the New Course : ");
				String co = sc.nextLine();

				String hql = "update Student s set s.course = :cou where s.id = :ed";
				Query q = (Query) session.createMutationQuery(hql);
				q.setParameter("cou", co);
				q.setParameter("ed", id);

				int result = q.executeUpdate();

				tx.commit();
				session.close();

				if (result > 0) {
					System.out.println("Student Course Updated Successfully!");
				} else {
					System.out.println("No student found with given ID!");
				}
				System.out.println();
				System.out.println();
				break;
			}

			case 6: {

				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();

				String hql = "update Student s set s.status = :cou where s.totalFees < 5000";
				Query q = (Query) session.createMutationQuery(hql);
				q.setParameter("cou", "DROPPED");

				int result = q.executeUpdate();

				tx.commit();
				session.close();

				System.out.println("Student Status Updated Successfully !");
				System.out.println();
				System.out.println();
				break;

			}

			case 7: {
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();

				String hql = "from Student order By totalFees desc";
				Query q = session.createQuery(hql, Student.class);

				List<Student> list = q.getResultList();
				for (Student s : list) {
					System.out.println(s);
				}
				tx.commit();
				session.close();
				System.out.println();
				System.out.println();
				break;
			}

			case 8: {
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();

				String hql = "Select count(s.id) from Student s";
				Query q = session.createQuery(hql, Long.class);
				long c = (long) q.getSingleResult();
				System.out.println("Totle Student : " + c);
				tx.commit();
				session.close();
				System.out.println();
				System.out.println();
				break;
			}

			case 9: {
				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();

				System.out.print("Enter the Student Id : ");
				int id = Integer.parseInt(sc.nextLine());

				String hql = "Delete Student s where s.id =:ed";
				Query q = (Query) session.createMutationQuery(hql);
				q.setParameter("ed", id);
				int result = q.executeUpdate();

				tx.commit();
				session.close();

				if (result > 0) {
					System.out.println("Student Delete Successfully!");
				} else {
					System.out.println("No student found with given ID!");
				}
				System.out.println();
				System.out.println();
				break;
			}

			case 10: {

				Session session = sessionFactory.openSession();
				Transaction tx = session.beginTransaction();

				String hql = "Delete Student s where s.status =:ed";
				Query q = (Query) session.createMutationQuery(hql);
				q.setParameter("ed", "DROPPED");
				int result = q.executeUpdate();

				tx.commit();
				session.close();

				if (result > 0) {
					System.out.println("Student Delete Successfully!");
				} else {
					System.out.println("No student found with given ID!");
				}
				System.out.println();
				System.out.println();
				break;
			}

			case 11: {
				Session session = sessionFactory.openSession();

				String q = "from Student where name like 'A%'";

				Query query = session.createQuery(q, Student.class);
				List<Student> list = query.getResultList();

				for (Student s1 : list) {
					System.out.println(s1);
				}

				session.close();
				System.out.println();
				System.out.println();
				break;
			}

			case 12: {
				Session session = sessionFactory.openSession();

				String q = "from Student where age between 20 and 30";

				Query query = session.createQuery(q, Student.class);
				List<Student> list = query.getResultList();

				for (Student s1 : list) {
					System.out.println(s1);
				}

				session.close();
				System.out.println();
				System.out.println();
				break;
			}

			case 13: {

				Session session = sessionFactory.openSession();

				String q = "from Student where course in ('Java','Python') ";

				Query query = session.createQuery(q, Student.class);
				List<Student> list = query.getResultList();

				for (Student s1 : list) {
					System.out.println(s1);
				}

				session.close();
				System.out.println();
				System.out.println();
				break;
			}

			case 14: {
				Session session = sessionFactory.openSession();

				String hql = "from Student s where s.totalFees = (select max(st.totalFees) from Student st)";
				Query<Student> query = session.createQuery(hql, Student.class);

				Student highest = query.getSingleResult();

				System.out.println("Student with Highest Fees: " + highest);

				session.close();
				System.out.println();
				System.out.println();
				break;
			}

			case 15: {
				Session session = sessionFactory.openSession();

				String hql = "select s.course, avg(s.totalFees) from Student s group by s.course";
				Query<Object[]> q = session.createQuery(hql, Object[].class);

				List<Object[]> results = q.getResultList();

				System.out.println("Average Fees per Course:");
				for (Object[] row : results) {
					String course = (String) row[0];
					Double avgFee = (Double) row[1];
					System.out.println(course + " -> " + avgFee);
				}

				session.close();
				System.out.println();
				System.out.println();
				break;
			}

			case 16: {
				x = 1;
				System.out.println("Exit ......");
				break;

			}

			default:
				System.out.println("⚠ Invalid choice! Please try again.");

			}

			if (x == 1) {
				break;
			}
		}

	}
}

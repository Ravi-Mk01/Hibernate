package CP;

import java.time.LocalDate;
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

/*
 * Scenario: Citizen ↔ Passport (One-to-One Bidirectional Association)

One Citizen has exactly one Passport.

One Passport is issued to exactly one Citizen.

You need to build a menu-driven Hibernate program covering CRUD + extra operations + HQL queries.

🔹 Assignment Questions

Add Citizen with Passport

Create a new citizen with name, age, and assign a passport with number and issue date.

Saving the citizen should also save the passport (bidirectional link).

View All Citizens with Passport Details

Display all citizens with their passport number and issue date.

Format:

Citizen: Ramesh | Age: 30 | Passport: P12345 | IssueDate: 2021-10-10


Update Citizen Age by Citizen ID

Update the age of a citizen by entering their ID.

Update Passport Issue Date by Passport Number

Update the issue date of a passport by entering its number.

Delete Citizen by ID (Cascade Delete Passport)

Deleting a citizen should also delete the linked passport.

Delete Passport by Passport Number

If you delete a passport, the linked citizen should not be deleted (remove association carefully).

HQL Query – Find Citizen by Passport Number

Using HQL, fetch the citizen who owns a given passport number.

HQL Query – Find Passport by Citizen Name

Using HQL, fetch passport details by citizen name.

HQL Query – List All Citizens Older than 25

Display names of citizens whose age > 25.

HQL Query – List All Passports Issued After 2020

Display passport numbers issued after the year 2020.
 */
public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
		SessionFactory sessionfactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		while (true) {
			System.out.println();
			System.out.println();
			System.out.println("===== Citizen - Passport Menu =====");
			System.out.println();
			System.out.println("1. Add Citizen with Passport");
			System.out.println("2. View All Citizens with Passport Details");
			System.out.println("3. Update Citizen Age by ID");
			System.out.println("4. Update Passport Issue Date by Number");
			System.out.println("5. Delete Citizen by ID (Cascade Delete Passport)");
			System.out.println("6. Delete Passport by Passport Number");
			System.out.println("7. Find Citizen by Passport Number");
			System.out.println("8. Find Passport by Citizen Name");
			System.out.println("9. List All Citizens Older than 25");
			System.out.println("10 List All Passports Issued After 2020");
			System.out.println("11.Display passport numbers issued after the year 2020");
			System.out.println("0. Exit");
			System.out.println();
			System.out.print("Enter choice: ");
			int choice = Integer.parseInt(sc.nextLine());

			int x = 0;

			switch (choice) {
			case 1: {
				System.out.println();
				System.out.println("----Fill the Citizen Details----");
				System.out.println();

				System.out.print("ID    : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.print("Name  : ");
				String name = sc.nextLine();

				System.out.print("Age   : ");
				int age = Integer.parseInt(sc.nextLine());

				System.out.println("-----Passport Details-----");
				System.out.print("ID       : ");
				int ed = Integer.parseInt(sc.nextLine());

				System.out.print("Number     : ");
				int num = Integer.parseInt(sc.nextLine());

				System.out.print("Issue Date : ");
				String date = sc.nextLine();
				LocalDate dat = LocalDate.parse(date);

				System.out.println();
				Citizen cit = new Citizen();
				cit.setC_id(id);
				cit.setName(name);
				cit.setAge(age);

				Passport pas = new Passport();
				pas.setP_id(ed);
				pas.setP_number(num);
				pas.setIssue_date(dat);
				cit.setPassport(pas);
				pas.setCitizen(cit);

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				session.persist(cit);
				tx.commit();
				session.clear();
				break;
			}

			case 2: {
			
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				String s = "from Citizen";
				Query query = session.createQuery(s, Citizen.class);
				List<Citizen> list = query.getResultList();
				System.out.println();
				System.out.println("___Citizen_Details___");
				System.out.println();
				for (Citizen a : list) {
					System.out.println("ID                  : " + a.getC_id());
					System.out.println("Name                : " + a.getName());
					System.out.println("Age                 : " + a.getAge());
					if (a.getPassport() != null) {
				        System.out.println("Passport Id         : " + a.getPassport().getP_id());
				        System.out.println("Passport Number     : " + a.getPassport().getP_number());
				        System.out.println("Passport Issue Date : " + a.getPassport().getIssue_date());
				    } else {
				        
				        System.out.println("Passport            : Not Assigned");
				    }
				    System.out.println();
				}

				tx.commit();
				session.close();
				break;
			}

			case 3: {
				System.out.print("Enter the Citizen ID : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.print("Enter the New Age : ");
				int age = Integer.parseInt(sc.nextLine());

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				Citizen cit = session.get(Citizen.class, id);
				if (cit != null) {
					cit.setAge(age);
					session.merge(cit);
					System.out.println("Citizen Age Updated Successfully");
				} else {
					System.out.println("Record Not Found !");
				}
				tx.commit();
				session.close();

				break;
			}

			case 4: {
				System.out.print("Enter the Passport Number : ");
				int num = Integer.parseInt(sc.nextLine());

				System.out.print("Enter the New Issue Date : ");
				String date = sc.nextLine();
				LocalDate dat = LocalDate.parse(date);

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				String q = "Update Passport set issue_date =:dates where p_number =:number";
				Query query = (Query) session.createMutationQuery(q);
				query.setParameter("dates", dat);
				query.setParameter("number", num);
				int u = query.executeUpdate();
				if (u > 0) {
					System.out.println("Issue Date Updated Successfully ");
				} else {
					System.out.println(" Invalid Passport Number !!");
				}
				tx.commit();
				session.close();

				break;
			}

			case 5: {
				System.out.print("Enter the Citizen ID : ");
				int id = Integer.parseInt(sc.nextLine());

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				Citizen cit = session.get(Citizen.class, id);
				if (cit != null) {
					session.remove(cit);
					System.out.println("Citizen Deleted Successfully");
				} else {
					System.out.println("Record Not Found !");
				}
				tx.commit();
				session.close();

				break;
			}

			case 6: {
				System.out.print("Enter the Passport Number : ");
				int number = Integer.parseInt(sc.nextLine());

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				String q = "from Passport where p_number =:number";
				Query query = session.createQuery(q, Passport.class);
				query.setParameter("number", number);
				Passport ps = (Passport) query.getSingleResult();
				int id = ps.getCitizen().getC_id();

				Citizen co = session.get(Citizen.class, id);

				if (co != null) {
					co.setPassport(null);
					session.remove(ps);
					System.out.println("Passport Deleted Succesfully !");
				} else {
					System.out.println("Invalid Passport Number !!");
				}
				tx.commit();
				session.close();

				break;
			}

			case 7: {

				System.out.print("Enter the Passport Number : ");
				int number = Integer.parseInt(sc.nextLine());

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				String q = "from Passport where p_number =:number";
				Query query = session.createQuery(q, Passport.class);
				query.setParameter("number", number);
				Passport ps = (Passport) query.getSingleResult();
				int id = ps.getCitizen().getC_id();

				Citizen co = session.get(Citizen.class, id);

				if (co != null) {
					System.out.println();
					System.out.println("ID                  : " + co.getC_id());
					System.out.println("Name                : " + co.getName());
					System.out.println("Age                 : " + co.getAge());
					System.out.println("Passport Id         : " + co.getPassport().getP_id());
					System.out.println("Passport Number     : " + co.getPassport().getP_number());
					System.out.println("Passport Issue Date : " + co.getPassport().getIssue_date());
					System.out.println();
				} else {
					System.out.println("Invalid Passport Number !!");
				}
				tx.commit();
				session.close();

				break;
			}

			case 8: {
				System.out.println();
				System.out.print("Enter the  Name : ");
				String name = sc.nextLine();

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				String q = "from Citizen where name=:na";
				Query query = session.createQuery(q, Citizen.class);
				query.setParameter("na", name);
				Citizen ci = (Citizen) query.getSingleResult();

				if (ci != null) {
					System.out.println();
					System.out.println("___Passport_Details___");
					System.out.println();
					System.out.println("Passport Id         : " + ci.getPassport().getP_id());
					System.out.println("Passport Number     : " + ci.getPassport().getP_number());
					System.out.println("Passport Issue Date : " + ci.getPassport().getIssue_date());
					System.out.println();
				} else {
					System.out.println("Invalid Citizen Name !!");

				}

				break;
			}

			case 9: {
				
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				String s = "from Citizen where age > 25";
				Query query = session.createQuery(s, Citizen.class);
				List<Citizen> list = query.getResultList();
				System.out.println();
				System.out.println("___Citizen___");
				System.out.println();
				for (Citizen a : list) {
					System.out.println("ID                  : " + a.getC_id());
					System.out.println("Name                : " + a.getName());
					System.out.println("Age                 : " + a.getAge());
					System.out.println("Passport Id         : " + a.getPassport().getP_id());
					System.out.println("Passport Number     : " + a.getPassport().getP_number());
					System.out.println("Passport Issue Date : " + a.getPassport().getIssue_date());
					System.out.println();
				}

				tx.commit();
				session.close();

				break;
			}

			case 10: {

				
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				String s = "from Passport where issue_date >:min";
				Query query = session.createQuery(s, Passport.class);
				LocalDate comparisonDate = LocalDate.of(2020, 1, 1);
				query.setParameter("min",comparisonDate);
				List<Passport> list = query.getResultList();

				System.out.println();
				System.out.println("___Passports___");
				System.out.println();
				for (Passport a : list) {
					System.out.println();
					System.out.println("Passport Id         : " + a.getP_id());
					System.out.println("Passport Number     : " + a.getP_number());
					System.out.println("Passport Issue Date : " + a.getIssue_date());
					System.out.println();
				}

				tx.commit();
				session.close();
				
				
				break;
			}

			case 11: {
 
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				String s = "select count(*) from Passport where issue_date >:min";
				Query query = session.createQuery(s, long.class);
				LocalDate comparisonDate = LocalDate.of(2020, 1, 1);
				query.setParameter("min",comparisonDate);
				long list = (long)query.getSingleResult();
				System.out.println();
				System.out.println("Totle Passport : "+list);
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

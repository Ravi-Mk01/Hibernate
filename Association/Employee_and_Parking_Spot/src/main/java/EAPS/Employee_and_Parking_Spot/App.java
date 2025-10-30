package EAPS.Employee_and_Parking_Spot;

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
 * 2.Scenario: Employee and Parking Spot
 * 
 * Description: A company assigns one parking spot to each employee. Each
 * Employee has exactly one ParkingSpot, and the ParkingSpot does not know about
 * the employee (unidirectional).
 * 
 * Requirements (CRUD operations):
 * 
 * Create a new employee along with a parking spot.
 * 
 * Read employee details including the assigned parking spot.
 * 
 * Update employee information or parking spot details (e.g., spot number).
 * 
 * Delete an employee (the parking spot should also be deleted if cascade is
 * used).
 * 
 * Tables:
 * 
 * employee: id, name, department
 * 
 * parking_spot: id, spotNumber, location
 * 
 */
public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
		SessionFactory sessionfactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		while (true) {
			System.out.println();
			System.out.println("====== Welcome To Employee and Parking Spot System======");
			System.out.println();
			System.out.println();
			System.out.println("1. Create a new employee along with a parking spot");
			System.out.println("2. Read employee details including the assigned parking spot");
			System.out.println("3. Update employee information or parking spot details");
			System.out.println("4. Delete an employee");
			System.out.println("5. Exit ");
			System.out.println();

			System.out.print("Enter Your Choice : ");
			int choice = Integer.parseInt(sc.nextLine());
			int x = 0;

			switch (choice) {

			case 1: {
				System.out.println("____Fill Employee Details____");

				System.out.print("ID    : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.print("Name  : ");
				String name = sc.nextLine();

				System.out.print("Departmant : ");
				String depart = sc.nextLine();

				System.out.println();

				System.out.println("____Fill Parking spot Details____");

				System.out.print("ID              : ");
				int ed = Integer.parseInt(sc.nextLine());

				System.out.print("Spot Number     : ");
				int sp = Integer.parseInt(sc.nextLine());

				System.out.print("Location        : ");
				String location = sc.nextLine();
				sc.nextLine();

				Parking_spotNo ps = new Parking_spotNo(ed, sp, location);

				Employee emp = new Employee(id, name, depart, ps);

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				session.persist(emp);
				tx.commit();
				session.close();
				System.out.println("Details Added Successfully !!");
				System.out.println();
				break;
			}

			case 2: {
				System.out.println();
				System.out.println("___All Employee and their Parking Spot ___");

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				String a = "from Employee";
				Query query = session.createQuery(a, Employee.class);
				List<Employee> list = query.getResultList();

				for (Employee u : list) {
					String name = u.getName();
					String Depa = u.getDepartmant();
					int d = u.getId();

					String b = "from Parking_spotNo b where b.id =:id";
					Query q = session.createQuery(b, Parking_spotNo.class);
					q.setParameter("id", d);
					List<Parking_spotNo> l = q.getResultList();

					for (Parking_spotNo c : l) {
						System.out.println("____Employee Details ___");
						System.out.println();
						System.out.println("ID          : " + d);
						System.out.println("Name        : " + name);
						System.out.println("Departmant  : " + Depa);
						System.out.println();
						System.out.println("___Parking Spot___");
						System.out.println();
						System.out.println("Id               : " + d);
						System.out.println("Spot Number      : " + c.getSpotNumber());
						System.out.println("Location         : " + c.getLocation());
						System.out.println();
					}

				}

				tx.commit();
				session.close();

				break;
			}

			case 3: {

				System.out.println("__Enter employee information or parking spot Detail for Updation __");
				System.out.print("Enter the Employee Id : ");
				int d = Integer.parseInt(sc.nextLine());

				System.out.println();
				System.out.println("What You want : 1.Update Employee Information , 2.Update Parking Spot Details ");
				System.out.print("Enter Your Choice : ");
				int select = Integer.parseInt(sc.nextLine());

				System.out.println();
				switch (select) {
				case 1: {

					System.out.println("What You want : 1.Update Employee Name , 2.Update Employee Departmant ");
					System.out.print("Enter Your Choice : ");
					int ch = Integer.parseInt(sc.nextLine());

					switch (ch) {
					case 1: {
						System.out.print("Enter the New Employee Name : ");
						String name = sc.nextLine();

						Session session = sessionfactory.openSession();
						Transaction tx = session.beginTransaction();

						String q = "Update Employee a set a.name =:name where a.id =:id";
						Query query = (Query) session.createMutationQuery(q);
						query.setParameter("name", name);
						query.setParameter("id", d);
						int y = query.executeUpdate();
						System.out.println();
						if (y > 0) {
							System.out.println("Employee Name Update Successfully !");
						} else {
							System.out.println(" Record Not Found ! ");
						}

						tx.commit();
						session.close();
						break;
					}

					case 2: {
						System.out.print("Enter the New Employee Departmant : ");
						String Depart = sc.nextLine();

						Session session = sessionfactory.openSession();
						Transaction tx = session.beginTransaction();

						String q = "Update Employee a set a.departmant =:name where a.id =:id";
						Query query = (Query) session.createMutationQuery(q);
						query.setParameter("name", Depart);
						query.setParameter("id", d);
						int y = query.executeUpdate();
						System.out.println();
						if (y > 0) {
							System.out.println("Employee Departmant Update Successfully !");
						} else {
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

				case 2: {

					System.out.println("What You want : 1.Update Parking Spot Number , 2.Update Parkig Spot Location ");
					System.out.print("Enter Your Choice : ");
					int ch = Integer.parseInt(sc.nextLine());

					switch (ch) {
					case 1: {
						System.out.print("Enter the New Parking Spot Number : ");
						int l = Integer.parseInt(sc.nextLine());

						Session session = sessionfactory.openSession();
						Transaction tx = session.beginTransaction();

						String q = "Update Parking_spotNo a set a.spotNumber =:name where a.id =:id";
						Query query = (Query) session.createMutationQuery(q);
						query.setParameter("name", l);
						query.setParameter("id", d);
						int y = query.executeUpdate();
						System.out.println();
						if (y > 0) {
							System.out.println("Parking Spot Number Update Successfully !");
						} else {
							System.out.println(" Record Not Found ! ");
						}

						tx.commit();
						session.close();
						break;
					}

					case 2: {
						System.out.print("Enter the New Parking Spot Location : ");
						String loca = sc.nextLine();

						Session session = sessionfactory.openSession();
						Transaction tx = session.beginTransaction();

						String q = "Update Parking_spotNo a set a.location =:name where a.id =:id";
						Query query = (Query) session.createMutationQuery(q);
						query.setParameter("name", loca);
						query.setParameter("id", d);
						int y = query.executeUpdate();
						System.out.println();
						if (y > 0) {
							System.out.println("Parking Spot Location Update Successfully !");
						} else {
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


				default:
					System.out.println(" Invalid choice! Please try again.");
				}
				
				break;
				
			}
				
				
				
				case 4: {

				    System.out.print("Enter the Employee ID : ");
				    int ed = Integer.parseInt(sc.nextLine());

				    Session session = sessionfactory.openSession();
				    Transaction tx = session.beginTransaction();

				    Employee emp = session.get(Employee.class, ed);

				    if (emp != null) {
				        session.remove(emp);  
				        System.out.println("Employee deleted successfully!");
				    } else {
				        System.out.println("Record Not Found!");
				    }

				    tx.commit();
				    session.close();
					break;
				}

				case 5:{
					x = 1;
					System.out.println("Exit...");
					break;
				}
				
				default:
					System.out.println(" Invalid choice! Please try again.");
			
				
				}
			
		
		
				   if(x==1) {
				    	break;
				    }
							
				
		}
			 
			}
	}


			

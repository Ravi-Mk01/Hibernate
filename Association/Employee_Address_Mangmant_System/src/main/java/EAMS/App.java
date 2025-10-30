package EAMS;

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
 * Assignment (Employee ↔ Address)
 * 
 * Create Operation
 * 
 * Design a Hibernate program where each Employee has exactly one Address and
 * each Address belongs to exactly one Employee.
 * 
 * Write code to add a new employee along with their address.
 * 
 * Ensure that saving the employee automatically saves the address
 * (bidirectional cascade).
 * 
 * Read Operation
 * 
 * Write a Hibernate program to display all employees along with their address
 * details.
 * 
 * Output format example:
 * 
 * EmpID: 1 | Name: Ajay | Dept: IT | Address: Indore, MP
 * 
 * 
 * Update Operation
 * 
 * Update an Employee’s department by entering their ID.
 * 
 * Ensure that the changes are reflected in the database.
 * 
 * Delete Operation
 * 
 * Delete an employee by ID.
 * 
 * Ensure that the associated address also gets deleted (because of
 * bidirectional cascade).
 * 
 * HQL Query – Find Employees by City
 * 
 * Using HQL, fetch all employees who live in a given city (e.g., Indore).
 * 
 * Display their names and departments.
 * 
 * HQL Query – Find Address by Employee Name
 * 
 * Using HQL, fetch the address details of an employee by entering their name.
 * 
 * Menu-Driven Requirement
 * 
 * Implement a menu-driven program with options:
 * 
 * 1. Add Employee with Address 2. View All Employees 3. Update Employee
 * Department 4. Delete Employee 5. Find Employee by City (HQL) 6. Find Address
 * by Employee Name (HQL) 0. Exit
 * 
 */
public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
		SessionFactory sessionfactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		System.out.println();
		System.out.println();

		System.out.println("========== Employee_Address_Mangmant_System =========");
		System.out.println();

		while (true) {
			System.out.println("1. Add Employee with Address");
			System.out.println("2. View All Employees");
			System.out.println("3. Update Employee Departmant");
			System.out.println("4. Delete Employee");
			System.out.println("5. Find Employee by City");
			System.out.println("6. Find Address By Employee Name");
			System.out.println("0. Exit");
			System.out.println();
			System.out.print("Enter Your Choice : ");
			int choice = Integer.parseInt(sc.nextLine());
			int x = 0;

			switch (choice) {
			case 1: {
				System.out.println();
				System.out.println("---Fill the Employee Details---");
				System.out.println();

				System.out.print(" ID         : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.print(" Name       : ");
				String name = sc.nextLine();

				System.out.print(" Department : ");
				String depart = sc.nextLine();

				System.out.print(" PinCode    : ");
				int pin = Integer.parseInt(sc.nextLine());

				System.out.print(" Address    :");
				String address = sc.nextLine();

				Employee emp = new Employee();
				emp.setId(id);
				emp.setName(name);
				emp.setDepartmant(depart);

				Address add = new Address();
				add.setId(pin);
				add.setAddress(address);
				add.setEmployee(emp);
				emp.setAddress(add);

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				session.persist(emp);
				tx.commit();
				session.close();

				System.out.println("Details Added Successfully !");
				break;
			}

			case 2: {
				Session session = sessionfactory.openSession();
				String q = "from Employee";
				Query query = session.createQuery(q, Employee.class);
				List<Employee> list = query.getResultList();
				System.out.println("---------Employee Details---------");
				
				for (Employee a : list) {
					System.out.println();
					System.out.println("ID         : " + a.getId());
					System.out.println("Name       : " + a.getName());
					System.out.println("Departmant : " + a.getDepartmant());
					System.out.println("PinCode    : " + a.getAddress().getId());
					System.out.println("Address    :" + a.getAddress().getAddress());
					System.out.println();
				}
				session.close();

				break;
			}
            
			case 3: {
			    System.out.print("Enter Employee ID to Update Department: ");
			    int id = Integer.parseInt(sc.nextLine());

			    System.out.print("Enter New Department : ");
			    String newDept = sc.nextLine();

			    Session session = sessionfactory.openSession();
			    Transaction tx = session.beginTransaction();

			    Employee emp = session.get(Employee.class, id);
			    if (emp != null) {
			        emp.setDepartmant(newDept);
			        session.merge(emp);
			        System.out.println("Department Updated Successfully!");
			    } else {
			        System.out.println("Employee Not Found!");
			    }
                
			    tx.commit();
			    session.close();
			    System.out.println();
			    break;
			}


			case 4: {
			    System.out.print("Enter Employee ID to Delete: ");
			    int id = Integer.parseInt(sc.nextLine());

			    Session session = sessionfactory.openSession();
			    Transaction tx = session.beginTransaction();

			    Employee emp = session.get(Employee.class, id);
			    if (emp != null) {
			        session.remove(emp); // cascade se address bhi delete
			        System.out.println("Employee Deleted Successfully!");
			    } else {
			        System.out.println("Employee Not Found!");
			    }
			   
			    tx.commit();
			    session.close();
			    System.out.println();
			    break;
			}

			case 5: {
			    System.out.print("Enter City/Address to Search: ");
			    String city = sc.nextLine();

			    Session session = sessionfactory.openSession();
			    String hql = "from Employee e where e.address.Address like :city";
			    Query<Employee> query = session.createQuery(hql, Employee.class);
			    query.setParameter("city", city );
			    List<Employee> list = query.getResultList();
                System.out.println();
			    if (list.isEmpty()) {
			        System.out.println("No Employee Found in " + city);
			    } else {
			        for (Employee e : list) {
			            System.out.println("Name: " + e.getName() + " | Dept: " + e.getDepartmant());
			        }
			    }
			    System.out.println();
			    session.close();
			    break;
			}

			case 6: {
			    System.out.print("Enter Employee Name: ");
			    String empName = sc.nextLine();

			    Session session = sessionfactory.openSession();
			    String hql = "select e.address from Employee e where e.name = :name";
			    Query<Address> query = session.createQuery(hql, Address.class);
			    query.setParameter("name", empName);

			    List<Address> list = query.getResultList();
			    if (list.isEmpty()) {
			        System.out.println("No Address Found for " + empName);
			    } else {
			        for (Address a : list) {
			            System.out.println("Address: " + a.getAddress() + " | Pin: " + a.getId());
			        }
			    }
			    System.out.println();
			    session.close();
			    break;
			}


			case 0: {
				x = 1;
				System.out.println("Exit....");
				break;
			}

			}

			if (x == 1) {
				break;
			}
		}

	}
}

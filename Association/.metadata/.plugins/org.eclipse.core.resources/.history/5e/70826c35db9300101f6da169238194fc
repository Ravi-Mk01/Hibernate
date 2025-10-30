package DE;

import java.time.LocalDate;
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
 * 1. Department ↔ Employees (One-to-Many Bidirectional Association)
 * 
 * A Department can have many Employees.
 * 
 * Each Employee belongs to exactly one Department.
 * 
 * Operations should include CRUD + HQL queries.
 * 
 * 🔹 Assignment Questions
 * 
 * Add Department with Employees
 * 
 * Create a department (e.g., "IT") and add multiple employees under it.
 * 
 * Saving the department should also save the employees (cascade).
 * 
 * Add Employee to an Existing Department
 * 
 * Add a new employee and assign them to an existing department by department
 * ID.
 * 
 * View All Departments with Employees
 * 
 * Display each department with its employees.
 * 
 * Example:
 * 
 * Department: IT -> Employee: Ramesh | Salary: 50000 -> Employee: Sita |
 * Salary: 60000
 * 
 * 
 * Update Employee Salary by Employee ID
 * 
 * Modify the salary of an employee.
 * 
 * Update Department Name by Department ID
 * 
 * Change the name of a department.
 * 
 * Delete Employee by ID
 * 
 * Remove one employee without affecting the department.
 * 
 * Delete Department by ID
 * 
 * Deleting a department should also delete all its employees (cascade).
 * 
 * 🔹 HQL Query Requirements
 * 
 * Find All Employees by Department Name
 * 
 * Input: Department name → Output: list of employees in that department.
 * 
 * Find Department of an Employee by Employee Name
 * 
 * Input: Employee name → Output: department details.
 * 
 * List Employees with Salary Greater than 50,000
 * 
 * Display employees across all departments with salary > 50k.
 * 
 * List Departments Having More than 3 Employees
 * 
 * 
 * 
 * Department (One)
 * 
 * deptId (Primary Key, Integer)
 * 
 * deptName (String)
 * 
 * location (String)
 * 
 * employees (List of Employee objects – One-to-Many mapping)
 * 
 * 🔹 Employee (Many)
 * 
 * empId (Primary Key, Integer)
 * 
 * name (String)
 * 
 * designation (String)
 * 
 * salary (Double)
 * 
 * department (Reference to Department – Many-to-One mapping) Use HQL to count
 * employees in each department and show only those with more than 3.
 * 
 * 🔹 Suggested Menu Options 1. Add Department with Employees 2. Add Employee to
 * Department 3. View All Departments and Employees 4. Update Employee Salary 5.
 * Update Department Name 6. Delete Employee 7. Delete Department 8. Find
 * Employees by Department (HQL) 9. Find Department by Employee Name (HQL) 10.
 * List Employees with Salary > given amount (HQL) 11. List Departments with
 * more than N employees (HQL) 0. Exit
 * 
 */
public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
		SessionFactory sessionfactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

		while (true) {
			System.out.println();
			System.out.println("Department ↔ Employees");
			System.out.println();
			System.out.println("===== Suggested Menu Options =====");
			System.out.println();
			System.out.println("1. Add Department with Employees");
			System.out.println("2. Add Employee to Department");
			System.out.println("3. View All Departments and Employees");
			System.out.println("4. Update Employee Salary");
			System.out.println("5. Update Department Name");
			System.out.println("6. Delete Employee");
			System.out.println("7. Delete Department");
			System.out.println("8. Find Employees by Department (HQL)");
			System.out.println("9. Find Department by Employee Name (HQL)");
			System.out.println("10. List Employees with Salary > given amount (HQL)");
			System.out.println("11. List Departments with more than N employees (HQL)");
			System.out.println("0. Exit");
			System.out.println();
			System.out.print("Enter choice: ");
			int choice = Integer.parseInt(sc.nextLine());

			int x = 0;

			switch (choice) {
			case 1: {
				System.out.println();
				System.out.println("_____Fill the Department - Employees Details_____");
				System.out.print("Department Id     : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.print("Department Name              : ");
				String name = sc.nextLine();

				System.out.print("Department Location          : ");
				String location = sc.nextLine();

				System.out.print("Enter the Number of Employee : ");
				int num = Integer.parseInt(sc.nextLine());

				Department dep = new Department();
				dep.setDeptId(id);
				dep.setDeptName(name);
				dep.setLocation(location);

				List<Employee> list = new ArrayList<>();
				for (int i = 0; i < num; i++) {
					System.out.println();

					System.out.print("Employee Id         : ");
					int ed = Integer.parseInt(sc.nextLine());

					System.out.print("Employee Name        : ");
					String names = sc.nextLine();

					System.out.print("Employee Designation : ");
					String desi = sc.nextLine();

					System.out.print("Employee Salary      : ");
					double salary = Double.parseDouble(sc.nextLine());

					Employee emp = new Employee();
					emp.setEmpId(ed);
					emp.setName(names);
					emp.setDesignation(desi);
					emp.setSalary(salary);
					emp.setDepa(dep);

					list.add(emp);
					System.out.println();
				}
				dep.setEmpl(list);

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				session.persist(dep);

				tx.commit();
				session.close();

				break;
			}

			case 2: {

				System.out.print("Enter the Departmant Id  : ");
				int id = Integer.parseInt(sc.nextLine());

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				Department dep = session.get(Department.class, id);
				System.out.print("Enter the Number of Employee  : ");

				int num = Integer.parseInt(sc.nextLine());
				if (dep != null) {

					List<Employee> list = new ArrayList<>();
					for (int i = 0; i < num; i++) {
						System.out.println();
						System.out.print("Employee Id           : ");
						int ed = Integer.parseInt(sc.nextLine());

						System.out.print("Employee Name         : ");
						String names = sc.nextLine();

						System.out.print("Employee Designation  : ");
						String desi = sc.nextLine();

						System.out.print("Employee Salary       : ");
						double salary = Double.parseDouble(sc.nextLine());

						Employee emp = new Employee();
						emp.setEmpId(ed);
						emp.setName(names);
						emp.setDesignation(desi);
						emp.setSalary(salary);
						emp.setDepa(dep);
						list.add(emp);
						System.out.println();
					}
					dep.setEmpl(list);
					System.out.println("Employee Added Successfully .......");

				} else {
					System.out.println("Invalid Department Id !!");
				}

				tx.commit();
				session.close();
				break;
			}

			case 3: {
				System.out.println();
				System.out.println("_____Department - Employees Details_____");
				System.out.println();

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();

				String q = "from Department";
				Query query = session.createQuery(q, Department.class);
				List<Department> depar = query.getResultList();
				for (Department d : depar) {
					System.out.println();
					System.out.print("|    Department Id        : " + d.getDeptId());
					System.out.print("|    Department Name      : " + d.getDeptName());
					System.out.print("|    Department Location  : " + d.getLocation());
					System.out.println();
					System.out.println("---Employee Details---");
					List<Employee> emp = d.getEmpl();
					for (Employee a : emp) {
						System.out.println();
						System.out.println("Employee Id           : " + a.getEmpId());

						System.out.println("Employee Name         : " + a.getName());

						System.out.println("Employee Designation  : " + a.getDesignation());

						System.out.println("Employee Salary       : " + a.getSalary());
						System.out.println();
					}
				}

				tx.commit();
				session.close();

				break;
			}

			case 4: {
				System.out.print("Enter the Employee Id  : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.print("Enter the New Salary   : ");
				double sal = Double.parseDouble(sc.nextLine());

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				Employee emp = session.get(Employee.class, id);
				if (emp != null) {
					emp.setSalary(sal);
					session.merge(emp);
					System.out.println(" Salary Updated Successfully !");
				} else {
					System.out.println("Invalid Employee Id !");
				}
				tx.commit();
				session.close();

				break;
			}

			case 5: {

				System.out.print("Enter the Employee Id      : ");
				int id = Integer.parseInt(sc.nextLine());

				System.out.print("Enter the New Department   : ");
				String dep = sc.nextLine();

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				Employee emp = session.get(Employee.class, id);
				if (emp != null) {
					emp.getDepa().setDeptName(dep);
					;
					session.merge(emp);
					System.out.println(" Department Updated Successfully !");
				} else {
					System.out.println("Invalid Employee Id !");
				}
				tx.commit();
				session.close();

				break;
			}

			case 6: {

				System.out.print("Enter the Employee Id      : ");
				int id = Integer.parseInt(sc.nextLine());

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				Employee emp = session.get(Employee.class, id);
				if (emp != null) {

					session.remove(emp);
					System.out.println(" Employee Deleted Successfully !");
				} else {
					System.out.println("Invalid Employee Id !");
				}
				tx.commit();
				session.close();

				break;
			}

			case 7: {

				System.out.print("Enter the Department Id      : ");
				int id = Integer.parseInt(sc.nextLine());

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				Department dep = session.get(Department.class, id);
				if (dep != null) {
					session.remove(dep);
					System.out.println(" Department Remove Successfully !");
				} else {
					System.out.println("Invalid Department3" + " Id !");
				}
				tx.commit();
				session.close();

				break;
			}

			case 8: {

				System.out.print("Enter the Department Name : ");
				String d_name = sc.nextLine();

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				String q = "from Employee e  where e.depa.deptName =:name";
				Query query = session.createQuery(q, Employee.class);
				query.setParameter("name", d_name);
				List<Employee> emp = query.getResultList();

				for (Employee a : emp) {
					System.out.println();
					System.out.println("Employee Id           : " + a.getEmpId());

					System.out.println("Employee Name         : " + a.getName());

					System.out.println("Employee Designation  : " + a.getDesignation());

					System.out.println("Employee Salary       : " + a.getSalary());
					System.out.println();
				}

				tx.commit();
				session.close();

				break;
			}

			case 9: {
				System.out.print("Enter the Employee Name : ");
				String d_name = sc.nextLine();

				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				String q = "select  e.depa from Employee e  where e.name =:name";
				Query query = session.createQuery(q, Department.class);
				query.setParameter("name", d_name);
				Department emp = (Department) query.getSingleResult();
				System.out.println();
				System.out.print("|    Department Id        : " + emp.getDeptId());
				System.out.print("|    Department Name      : " + emp.getDeptName());
				System.out.print("|    Department Location  : " + emp.getLocation());
				System.out.println();

				tx.commit();
				session.close();

				break;
			}

			case 10: {

				System.out.print("Enter the Amount : ");
				double amoun = Double.parseDouble(sc.nextLine());
				
				Session session = sessionfactory.openSession();
				Transaction tx = session.beginTransaction();
				
				String q = "from Employee e  where e.salary > :salary";
				Query query = session.createQuery(q, Employee.class);
				query.setParameter("salary", amoun);
				List<Employee> emp = query.getResultList();

				for (Employee a : emp) {
					System.out.println();
					System.out.println("Employee Id           : " + a.getEmpId());

					System.out.println("Employee Name         : " + a.getName());

					System.out.println("Employee Designation  : " + a.getDesignation());

					System.out.println("Employee Salary       : " + a.getSalary());
					System.out.println();
				}

				tx.commit();
				session.close();

				break;
			}

			case 11: {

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

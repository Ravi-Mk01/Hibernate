package com.Employee_Payroll_Management_System;

import java.sql.Date;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                .configure("hibernate.cfg.xml").build();
        SessionFactory sessionFactory = new MetadataSources(registry).buildMetadata().buildSessionFactory();

        System.out.println("===== Employee Payroll Management System =====");

        while (true) {
            System.out.println("\nChoose an operation:");
            System.out.println("1. Insert Employee");
            System.out.println("2. Fetch Employee by ID");
            System.out.println("3. Update Employee Salary by ID");
            System.out.println("4. Deactivate Employee by ID");
            System.out.println("5. Delete Employee by ID");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: {
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.print("Enter Employee ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter Employee Code: ");
                    String code = sc.nextLine();
                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = Double.parseDouble(sc.nextLine());
                    System.out.print("Enter Status (leave blank for Active): ");
                    String status = sc.nextLine();
                    if (status.isEmpty()) status = "Active"; // default status
                    System.out.print("Enter Joining Date (yyyy-MM-dd): ");
                    String dateStr = sc.nextLine();
                    Date joinDate = Date.valueOf(dateStr);

                    Employee emp = new Employee(id, code, name, dept, salary, status, joinDate);
                    session.persist(emp);

                    tx.commit();
                    session.close();
                    System.out.println("✅ Employee inserted successfully!");
                    break;
                }

                case 2: {
                    Session session = sessionFactory.openSession();
                    System.out.print("Enter Employee ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    Employee emp = session.get(Employee.class, id);

                    if (emp != null) {
                        System.out.println(emp);
                    } else {
                        System.out.println("❌ Employee not found!");
                    }
                    session.close();
                    break;
                }

                case 3: {
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.print("Enter Employee ID to update salary: ");
                    int id = Integer.parseInt(sc.nextLine());
                    Employee emp = session.get(Employee.class, id);

                    if (emp != null) {
                        System.out.print("Enter new Salary: ");
                        double newSalary = Double.parseDouble(sc.nextLine());
                        emp.setSalary(newSalary);
                        session.merge(emp);
                        tx.commit();
                        System.out.println("✅ Salary updated successfully!");
                    } else {
                        System.out.println("❌ Employee not found!");
                        tx.rollback();
                    }
                    session.close();
                    break;
                }

                case 4: {
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.print("Enter Employee ID to deactivate: ");
                    int id = Integer.parseInt(sc.nextLine());
                    Employee emp = session.get(Employee.class, id);

                    if (emp != null) {
                        emp.setStatus("Inactive");
                        session.merge(emp);
                        tx.commit();
                        System.out.println("✅ Employee deactivated successfully!");
                    } else {
                        System.out.println("❌ Employee not found!");
                        tx.rollback();
                    }
                    session.close();
                    break;
                }

                case 5: {
                    Session session = sessionFactory.openSession();
                    Transaction tx = session.beginTransaction();

                    System.out.print("Enter Employee ID to delete: ");
                    int id = Integer.parseInt(sc.nextLine());
                    Employee emp = session.get(Employee.class, id);

                    if (emp != null) {
                        session.remove(emp);
                        tx.commit();
                        System.out.println("✅ Employee deleted successfully!");
                    } else {
                        System.out.println("❌ Employee not found!");
                        tx.rollback();
                    }
                    session.close();
                    break;
                }

                case 6: {
                    System.out.println("Exiting... Goodbye!");
                    sessionFactory.close();
                    sc.close();
                    System.exit(0);
                    break;
                }

                default:
                    System.out.println("⚠ Invalid choice! Please try again.");
            }
        }
    }
}

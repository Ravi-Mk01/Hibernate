package com.Employee_Payroll_Management_System;

import jakarta.persistence.*;

import java.sql.Date;

@Entity
@Table(name = "employees", uniqueConstraints = { @UniqueConstraint(columnNames = { "employeeCode" }) })
public class Employee {

	@Id
	private int employeeId;

	@Column(nullable = false, unique = true)
	private String employeeCode;

	@Column(nullable = false)
	private String name;

	@Column(nullable = false)
	private String department;

	private double salary;

	@Column(nullable = false)
	private String status = "Active"; // default

	private Date joiningDate;

	public Employee() {
	}

	public Employee(int employeeId, String employeeCode, String name, String department, double salary, String status,
			Date joiningDate) {
		this.employeeId = employeeId;
		this.employeeCode = employeeCode;
		this.name = name;
		this.department = department;
		this.salary = salary;
		this.status = (status == null || status.isEmpty()) ? "Active" : status;
		this.joiningDate = joiningDate;
	}

	// Getters & Setters
	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeCode() {
		return employeeCode;
	}

	public void setEmployeeCode(String employeeCode) {
		this.employeeCode = employeeCode;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = (status == null || status.isEmpty()) ? "Active" : status;
	}

	public Date getJoiningDate() {
		return joiningDate;
	}

	public void setJoiningDate(Date joiningDate) {
		this.joiningDate = joiningDate;
	}

	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", employeeCode=" + employeeCode + ", name=" + name
				+ ", department=" + department + ", salary=" + salary + ", status=" + status + ", joiningDate="
				+ joiningDate + "]";
	}

	
}



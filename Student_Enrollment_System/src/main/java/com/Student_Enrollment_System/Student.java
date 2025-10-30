
package com.Student_Enrollment_System;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)  // Auto Increment Primary Key
	private int id ;
    
    @Column(name="Roll_No", nullable=false, unique=true) // Null value not allow, only Unique values allow
	private String RollNo;
    
    @Column(name="Name", nullable=false)// Null value not allow
	private String name;
    
    @Column(name="Course", nullable=false)// Null value not allow
	private String course;
    
    @Column(name="Email", nullable=false)//  Null value not allow, only Unique values allow
	private String email;
    
    
	private int yearOfStudy;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getRollNo() {
		return RollNo;
	}
	public void setRollNo(String rollNo) {
		RollNo = rollNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getYearOfStudy() {
		return yearOfStudy;
	}
	public void setYearOfStudy(int yearOfStudy) {
		this.yearOfStudy = yearOfStudy;
	}
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Student(int id, String rollNo, String name, String course, String email, int yearOfStudy) {
		super();
		this.id = id;
		RollNo = rollNo;
		this.name = name;
		this.course = course;
		this.email = email;
		this.yearOfStudy = yearOfStudy;
	}
	
	@Override
	public String toString() {
		return "Student [id=" + id + ", RollNo=" + RollNo + ", name=" + name + ", course=" + course + ", email=" + email
				+ ", yearOfStudy=" + yearOfStudy + "]";
	}
	
	
	
	
}

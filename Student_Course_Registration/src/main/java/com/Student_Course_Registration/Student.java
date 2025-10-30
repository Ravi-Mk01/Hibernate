package com.Student_Course_Registration;

import javax.annotation.processing.Generated;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;	
	

	@Entity
	public class Student {
		@Id
		@GeneratedValue (strategy=GenerationType.IDENTITY)
		private long id;
		
		@Column(nullable=false)
		private String name;
		
		@Column(unique=true)
		private String email;
		
		private int age;
		private String course;
		private String status;
		private Double totalFees;
		public Student(long id, String name, String email, int age, String course, String status, Double totalFees) {
			super();
			this.id = id;
			this.name = name;
			this.email = email;
			this.age = age;
			this.course = course;
			this.status = status;
			this.totalFees = totalFees;
		}
		public Student(String name, String email, int age, String course, String status, Double totalFees) {
			super();
			this.name = name;
			this.email = email;
			this.age = age;
			this.course = course;
			this.status = status;
			this.totalFees = totalFees;
		}
		public Student() {
			super();
			// TODO Auto-generated constructor stub
		}
		public long getId() {
			return id;
		}
		public void setId(long id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public int getAge() {
			return age;
		}
		public void setAge(int age) {
			this.age = age;
		}
		public String getCourse() {
			return course;
		}
		public void setCourse(String course) {
			this.course = course;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public Double getTotalFees() {
			return totalFees;
		}
		public void setTotalFees(Double totalFees) {
			this.totalFees = totalFees;
		}
		@Override
		public String toString() {
			return "Student [id=" + id + ", name=" + name + ", email=" + email + ", age=" + age + ", course=" + course
					+ ", status=" + status + ", totalFees=" + totalFees + "]";
		}
		
		
		
		
	}
	
	
	
	
	
	
	
	
	

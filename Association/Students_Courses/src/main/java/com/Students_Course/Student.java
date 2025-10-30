package com.Students_Course;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Student {
      
	 @Id
	 private int Student_id;
	 private String name;
	 private int age;
	 
	 @ManyToMany(cascade = CascadeType.ALL)
	 private List<courses> course;

	public int getStudent_id() {
		return Student_id;
	}

	public void setStudent_id(int student_id) {
		Student_id = student_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public List<courses> getCourse() {
		return course;
	}

	public void setCourse(List<courses> course) {
		this.course = course;
	}

	
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Student(int student_id, String name, int age, List<courses> course) {
		super();
		Student_id = student_id;
		this.name = name;
		this.age = age;
		this.course = course;
	}
	 
	 
}

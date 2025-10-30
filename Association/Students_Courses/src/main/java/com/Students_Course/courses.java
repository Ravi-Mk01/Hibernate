package com.Students_Course;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

@Entity
public class courses {

	@Id
	private int course_id;
	private String name;

	@ManyToMany(mappedBy = "course" ,cascade = CascadeType.ALL)
	private List<Student> student;

	public int getCourse_id() {
		return course_id;
	}

	public void setCourse_id(int course_id) {
		this.course_id = course_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Student> getStudent() {
		return student;
	}

	public void setStudent(List<Student> student) {
		this.student = student;
	}

	public courses() {
		super();
		// TODO Auto-generated constructor stub
	}

	public courses(int course_id, String name, List<Student> student) {
		super();
		this.course_id = course_id;
		this.name = name;

		this.student = student;
	}

}

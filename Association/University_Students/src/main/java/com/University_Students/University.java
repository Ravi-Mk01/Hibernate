package com.University_Students;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class University {

	 @Id
	 private int univid;
	 private String univName;
	 private String univlocation;
	 
	 @OneToMany(mappedBy = "uni",cascade = CascadeType.ALL)
	 private List<Student> student;

	public int getUnivid() {
		return univid;
	}

	public void setUnivid(int univid) {
		this.univid = univid;
	}

	public String getUnivName() {
		return univName;
	}

	public void setUnivName(String univName) {
		this.univName = univName;
	}

	public String getUnivlocation() {
		return univlocation;
	}

	public void setUnivlocation(String univlocation) {
		this.univlocation = univlocation;
	}

	public List<Student> getStudent() {
		return student;
	}

	public void setStudent(List<Student> student) {
		this.student = student;
	}

	public University() {
		super();
		// TODO Auto-generated constructor stub
	}

	public University(int univid, String univName, String univlocation, List<Student> student) {
		super();
		this.univid = univid;
		this.univName = univName;
		this.univlocation = univlocation;
		this.student = student;
	}

	@Override
	public String toString() {
		return "University [univid=" + univid + ", univName=" + univName + ", univlocation=" + univlocation
				+ ", student=" + student + "]";
	}
	 
	 
}

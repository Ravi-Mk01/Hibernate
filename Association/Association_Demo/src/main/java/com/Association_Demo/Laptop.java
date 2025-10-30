
package com.Association_Demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Laptop {

	@Id
	private int id;
	
	private String name;
	
	@OneToOne(  )
	private Student students;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Laptop(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public Laptop() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
}

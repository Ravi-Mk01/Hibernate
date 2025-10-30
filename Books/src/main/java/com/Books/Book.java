package com.Books;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Book {
	
	   @Id
       private int id ;
	   
	   @Column( nullable=false)
       private String name;
	   
	   @Column( nullable=false, unique=true)
       private String tittle;
	   
	   @Column( nullable=false)
       private double price;
	   
	   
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
	public String getTittle() {
		return tittle;
	}
	public void setTittle(String tittle) {
		this.tittle = tittle;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public Book() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Book(int id, String name, String tittle, double price) {
		super();
		this.id = id;
		this.name = name;
		this.tittle = tittle;
		this.price = price;
	}
	@Override
	public String toString() {
		return "Book [id=" + id + ", name=" + name + ", tittle=" + tittle + ", price=" + price + "]";
	}
       
       
       
}

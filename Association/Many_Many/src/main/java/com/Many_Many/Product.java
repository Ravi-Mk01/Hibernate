package com.Many_Many;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Product {

	 @Id
	 private int id;
	 private String name;
	 private double price;

	 @ManyToMany(mappedBy = "products")
     private Set<Order> oder = new HashSet<>();

	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}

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

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public Set<Order> getOder() {
		return oder;
	}

	public void setOder(Set<Order> oder) {
		this.oder = oder;
	}

	public Product(int id, String name, double price, Set<Order> oder) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.oder = oder;
	}

	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", price=" + price + ", oder=" + oder + "]";
	}
	
	
	
}


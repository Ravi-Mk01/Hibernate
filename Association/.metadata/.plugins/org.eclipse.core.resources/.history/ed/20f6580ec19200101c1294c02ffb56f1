package com.Many_Many;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name="orders")
public class Order {

	@Id
	private int oid;
	
	@Temporal(TemporalType.DATE)
	private java.util.Date purchaseDate;
	
	@ManyToMany
	@JoinTable(name="product_Order")
	private Set<Product> products = new HashSet();

	public int getOid() {
		return oid;
	}

	public void setOid(int oid) {
		this.oid = oid;
	}

	public java.util.Date getPurchaseDate() {
		return purchaseDate;
	}

	public void setPurchaseDate(java.util.Date purchaseDate) {
		this.purchaseDate = purchaseDate;
	}

	public Set<Product> getProducts() {
		return products;
	}

	public void setProducts(Set<Product> products) {
		this.products = products;
	}

	public Order() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Order(int oid, Date purchaseDate, Set<Product> products) {
		super();
		this.oid = oid;
		this.purchaseDate = purchaseDate;
		this.products = products;
	}

	@Override
	public String toString() {
		return "Order [oid=" + oid + ", purchaseDate=" + purchaseDate + ", products=" + products + "]";
	}


	
    

}

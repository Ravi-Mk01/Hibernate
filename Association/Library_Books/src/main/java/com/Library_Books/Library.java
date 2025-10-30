package com.Library_Books;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Library {

	 @Id
	 private int library_id;
	 private String library_name;
	 private String location;
	 
	 @OneToMany(mappedBy = "library",cascade = CascadeType.ALL)
	 private List<Book> book;

	public int getLibrary_id() {
		return library_id;
	}

	public void setLibrary_id(int library_id) {
		this.library_id = library_id;
	}

	public String getLibrary_name() {
		return library_name;
	}

	public void setLibrary_name(String library_name) {
		this.library_name = library_name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public List<Book> getBook() {
		return book;
	}

	public void setBook(List<Book> book) {
		this.book = book;
	}

	public Library(int library_id, String library_name, String location, List<Book> book) {
		super();
		this.library_id = library_id;
		this.library_name = library_name;
		this.location = location;
		this.book = book;
	}

	public Library() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Library [library_id=" + library_id + ", library_name=" + library_name + ", location=" + location
				+ ", book=" + book + "]";
	}
	 
	 

}

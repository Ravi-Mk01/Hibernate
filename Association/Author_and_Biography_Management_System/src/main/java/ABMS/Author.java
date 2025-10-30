package ABMS;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Author {
    
	@Id
	private int id ;
	private String name;
	private String email;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Biography biography;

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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Biography getBiography() {
		return biography;
	}

	public void setBiography(Biography biography) {
		this.biography = biography;
	}

	public Author() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Author(int id, String name, String email, Biography biography) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.biography = biography;
	}

	@Override
	public String toString() {
		return "Author [id=" + id + ", name=" + name + ", email=" + email + ", biography=" + biography + "]";
	}
	
	
	
}

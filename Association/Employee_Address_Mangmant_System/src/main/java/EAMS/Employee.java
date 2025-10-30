package EAMS;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Employee {

	  @Id
	  private int id;
	  private String name;
	  private String Departmant;
	  
	   @OneToOne(cascade = CascadeType.ALL)
	  private Address address;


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


	public String getDepartmant() {
		return Departmant;
	}


	public void setDepartmant(String departmant) {
		Departmant = departmant;
	}


	public Address getAddress() {
		return address;
	}


	public void setAddress(Address address) {
		this.address = address;
	}


	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Employee(int id, String name, String departmant, Address address) {
		super();
		this.id = id;
		this.name = name;
		Departmant = departmant;
		this.address = address;
	}


	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", Departmant=" + Departmant + ", address=" + address + "]";
	}
	  
	  
	  
	  
}

package EAPS.Employee_and_Parking_Spot;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Employee {

	@Id
	private int id;
	private String name;
	private String departmant;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Parking_spotNo park ;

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
		return departmant;
	}

	public void setDepartmant(String departmant) {
		this.departmant = departmant;
	}

	public Parking_spotNo getPark() {
		return park;
	}

	public void setPark(Parking_spotNo park) {
		this.park = park;
	}

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employee(int id, String name, String departmant, Parking_spotNo park) {
		super();
		this.id = id;
		this.name = name;
		this.departmant = departmant;
		this.park = park;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", departmant=" + departmant + ", park=" + park + "]";
	}
	
	
}

package CP;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Citizen {
     
	  @Id
	  private int c_id;
	  private String name;
	  private int age ;
	  
	  
	  @OneToOne(cascade = CascadeType.ALL)
	  private Passport passport;

	public int getC_id() {
		return c_id;
	}

	public void setC_id(int c_id) {
		this.c_id = c_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Passport getPassport() {
		return passport;
	}

	public void setPassport(Passport passport) {
		this.passport = passport;
	}
	
	

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}


	public Citizen(int c_id, String name, int age, Passport passport) {
		super();
		this.c_id = c_id;
		this.name = name;
		this.age = age;
		this.passport = passport;
	}

	public Citizen() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Citizen [c_id=" + c_id + ", name=" + name + ", passport=" + passport + "]";
	}
	  
	  
	  
}

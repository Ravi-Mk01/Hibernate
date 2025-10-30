package CP;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Passport {
    
	@Id
	private int p_id;
	
	private int p_number;
	
	private LocalDate issue_date; 
	
	@OneToOne(mappedBy = "passport",cascade = CascadeType.PERSIST)
	private Citizen citizen ;

	public int getP_id() {
		return p_id;
	}

	public void setP_id(int p_id) {
		this.p_id = p_id;
	}

	public int getP_number() {
		return p_number;
	}

	public void setP_number(int p_number) {
		this.p_number = p_number;
	}

	public LocalDate getIssue_date() {
		return issue_date;
	}

	public void setIssue_date(LocalDate issue_date) {
		this.issue_date = issue_date;
	}

	public Citizen getCitizen() {
		return citizen;
	}

	public void setCitizen(Citizen citizen) {
		this.citizen = citizen;
	}

	
	public Passport(int p_id, int p_number, LocalDate issue_date, Citizen citizen) {
		super();
		this.p_id = p_id;
		this.p_number = p_number;
		this.issue_date = issue_date;
		this.citizen = citizen;
	}

	public Passport() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Passport [p_id=" + p_id + ", p_number=" + p_number + ", issue_date=" + issue_date + ", citizen="
				+ citizen + "]"; 
	}
	
	
	
	
}
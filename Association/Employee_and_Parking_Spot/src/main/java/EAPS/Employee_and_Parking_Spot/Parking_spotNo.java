package EAPS.Employee_and_Parking_Spot;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Parking_spotNo {

	 @Id
	 private int id ;
	 private int spotNumber;
	 private String location;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getSpotNumber() {
		return spotNumber;
	}
	public void setSpotNumber(int spotNumber) {
		this.spotNumber = spotNumber;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Parking_spotNo() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Parking_spotNo(int id, int spotNumber, String location) {
		super();
		this.id = id;
		this.spotNumber = spotNumber;
		this.location = location;
	}
	@Override
	public String toString() {
		return "Parking_spotNo [id=" + id + ", spotNumber=" + spotNumber + ", location=" + location + "]";
	}

	 
	 
	 
	 
	 
}

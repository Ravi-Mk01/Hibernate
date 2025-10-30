package DE;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;

@Entity
public class Department {

	 @Id
	 private int deptId;
	 private String deptName;
	 private String location;
	 
	 @OneToMany(mappedBy = "depa",cascade = CascadeType.ALL)
	 private List<Employee> empl;

	public int getDeptId() {
		return deptId;
	}

	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public List<Employee> getEmpl() {
		return empl;
	}

	public void setEmpl(List<Employee> empl) {
		this.empl = empl;
	}

	public Department(int deptId, String deptName, String location, List<Employee> empl) {
		super();
		this.deptId = deptId;
		this.deptName = deptName;
		this.location = location;
		this.empl = empl;
	}

	public Department() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Department [deptId=" + deptId + ", deptName=" + deptName + ", location=" + location + ", empl=" + empl
				+ "]";
	}
	 
	 
}

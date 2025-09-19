package stereotypeannotation;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
public class Emp {
	private int empId;
	private String empName;
	private List<String> phno ;
	private Set<String> address;
	private Map<String,String> course;
	private Properties props;
	public Emp() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Emp(int empId, String empName, List<String> phno, Set<String> address, Map<String, String> course,
			Properties props) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.phno = phno;
		this.address = address;
		this.course = course;
		this.props = props;
	}
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public List<String> getPhno() {
		return phno;
	}
	public void setPhno(List<String> phno) {
		this.phno = phno;
	}
	public Set<String> getAddress() {
		return address;
	}
	public void setAddress(Set<String> address) {
		this.address = address;
	}
	public Map<String, String> getCourse() {
		return course;
	}
	public void setCourse(Map<String, String> course) {
		this.course = course;
	}
	public Properties getProps() {
		return props;
	}
	public void setProps(Properties props) {
		this.props = props;
	}
	@Override
	public String toString() {
		return "Emp [empId=" + empId + ", empName=" + empName + ", phno=" + phno + ", address=" + address + ", course="
				+ course + ", props=" + props + "]";
	}
	
	

}

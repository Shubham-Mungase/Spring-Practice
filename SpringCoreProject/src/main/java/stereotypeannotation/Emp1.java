package stereotypeannotation;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
@Component("Emp1")
@Scope("prototype")
public class Emp1 {
	@Value("1")
	private int empId;
	@Value("Shubham")
	private String empName;
//	@Value("#{myphones}")
	@Autowired
	private List<String> myphones ;
//	@Value("#{myAddress}")
	@Autowired
	private Set<String> myAddress;
//	@Value("#{myCourses}")
	@Autowired
	private Map<String,String> myCourses;
//	@Value("#{myProperties}")
	@Autowired
	private Properties myProperties;
	public Emp1() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Emp1(int empId, String empName, List<String> myphones, Set<String> myAddress, Map<String, String> myCourses,
			Properties myProperties) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.myphones = myphones;
		this.myAddress = myAddress;
		this.myCourses = myCourses;
		this.myProperties = myProperties;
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
	public List<String> getMyphones() {
		return myphones;
	}
	public void setMyphones(List<String> myphones) {
		this.myphones = myphones;
	}
	public Set<String> getMyAddress() {
		return myAddress;
	}
	public void setMyAddress(Set<String> myAddress) {
		this.myAddress = myAddress;
	}
	public Map<String, String> getMyCourses() {
		return myCourses;
	}
	public void setMyCourses(Map<String, String> myCourses) {
		this.myCourses = myCourses;
	}
	public Properties getMyProperties() {
		return myProperties;
	}
	public void setMyProperties(Properties myProperties) {
		this.myProperties = myProperties;
	}
	@Override
	public String toString() {
		return "Emp1 [empId=" + empId + ", empName=" + empName + ", myphones=" + myphones + ", myAddress=" + myAddress
				+ ", myCourses=" + myCourses + ", myProperties=" + myProperties + "]";
	}
	
	

}

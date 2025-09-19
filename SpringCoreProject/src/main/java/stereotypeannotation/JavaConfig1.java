package stereotypeannotation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "stereotypeannotation")
public class JavaConfig1 {
	@Bean
	public List<String> myphones()
	{
		List<String> plist=new ArrayList<String>();
		plist.add("888888");
		plist.add("999999");
		plist.add("000000");
		plist.add("777777");
		return plist;
	}
	@Bean
	public Set<String> myAddress()
	{
		HashSet<String> set=new HashSet<String>();
		set.add("Nagar");
		set.add("Pune");
		set.add("Mumbai");
		return set;
	}
	@Bean
	public Map<String, String> myCourses()
	{
		Map<String,String> map=new HashMap<String, String>();
		map.put("C prog", "2 months");
		map.put("Python", "3 months");
		map.put("Java", "1 months");
		return map;
	}
	@Bean
	public Properties myProperties()
	{
		Properties properties=new Properties();
		properties.put("Uname", "Shubham");
		properties.put("pass","1234");
		return properties;
	}
//	@Bean
//	@Scope("prototype")
//	public Emp getEmp()
//	{
//		Emp emp=new Emp();
//		emp.setEmpId(1);
//		emp.setEmpName("Shubham");
//		emp.setAddress(myAddress());
//		emp.setCourse(myCourses());
//		emp.setPhno(myphones());
//		emp.setProps(myProperties());
//		return emp;
//	}
}

package stereotypeannotation;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
public class TestClass {

	public static void main(String[] args) {
		AbstractApplicationContext context=new AnnotationConfigApplicationContext(JavaConfig1.class);
		Emp1 emp=context.getBean("Emp1",Emp1.class);
		System.out.println(emp);
		System.out.println(emp.hashCode());
//		Emp emp1=context.getBean("getEmp",Emp.class);
//		System.out.println(emp1);
//		System.out.println(emp1.hashCode());
	}
}

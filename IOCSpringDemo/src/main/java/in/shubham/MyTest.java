package in.shubham;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MyTest {
	
	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("spring-beans.xml");
		FoodShop fs=context.getBean(FoodShop.class);
		
		fs.paymentProcess(1200.0);
	}

}

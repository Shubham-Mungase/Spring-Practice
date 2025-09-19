package springmvc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import springmvc.service.PaymentService;
import springmvc.service.PaymentServiceImpl;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context =new ClassPathXmlApplicationContext("springmvc\\config.xml");
        PaymentService paymentService=context.getBean("payment",PaymentServiceImpl.class);
        paymentService.makePayment(10000);
    }
}

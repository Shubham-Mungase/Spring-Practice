package springmvc.service;

public class PaymentServiceImpl implements PaymentService{

	@Override
	public void makePayment(int amt) {
		System.out.println("Amount debited"+amt);
		System.out.println("Amount Credited"+amt);
		
	}

}

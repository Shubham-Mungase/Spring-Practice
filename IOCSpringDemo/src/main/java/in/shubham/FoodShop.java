package in.shubham;

public class FoodShop {
	
	private IPayment payment;
	
	
	
	public FoodShop(IPayment payment) {
		super();
		this.payment = payment;
	}

	public IPayment getPayment() {
		return payment;
	}

	public void setPayment(IPayment payment) {
		this.payment = payment;
	}





	public FoodShop() {
		super();
		System.out.println("Food shop :: Constructor");
	}
	

	
	
	
	public void paymentProcess(double amt)
	{
		boolean status=payment.makePayment(amt);
		
		if(status)
		{
			System.out.println("Payment successfull......");
		}
		else
		{
			System.out.println("Payment Not successfull......");
		}
	}

}

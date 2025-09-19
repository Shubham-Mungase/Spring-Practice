package in.shubham;

public class CreditCard implements IPayment{

	
	public CreditCard() {
		super();
		System.out.println("Credit card :: Constructor");
	}

	@Override
	public boolean makePayment(double amt) {
		System.out.println("Credit card payment..."+amt);
		return true;
	}

}

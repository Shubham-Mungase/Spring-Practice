package in.shubham;

public class DebitCard implements IPayment{

	
	public DebitCard() {
		System.out.println("This is DebitCard :: Constructor");
	}

	@Override
	public boolean makePayment(double amt) {
		System.out.println("Debit card payment......"+amt);
		return true;
	}
	
	 

}

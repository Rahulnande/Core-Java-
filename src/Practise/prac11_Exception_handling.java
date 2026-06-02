package Practise;


class invalidcustomexception extends Exception{
	
	public invalidcustomexception(String msg) {
		super(msg);
	}
}
class Bank{
	double balance=1000;
	 public void withdraw(int amount)throws invalidcustomexception {
		if(balance-amount<500)
		{
			throw new invalidcustomexception("minimum balance should be 500");
		}
		else {
			balance-=amount;
			System.out.println("Withdraw successful. Balance: " + balance);
		}
		
	}
}
public class prac11_Exception_handling extends Exception {
	public static void main(String[] args) throws ArithmeticException {
		try {
			int a=1,b=0;
			int c=a/b;
			
			
		}
		catch (ArithmeticException e) {
			System.out.println("0 not divisible");
		}
		catch (ArrayIndexOutOfBoundsException   e) {
			System.out.println("Error");
		}
		finally {
			System.out.println("continueee with progam");
		}
		
		Bank b= new Bank();
		try {
			b.withdraw(500);
		} catch (invalidcustomexception e) {
			
			e.printStackTrace();
		}
	}

}

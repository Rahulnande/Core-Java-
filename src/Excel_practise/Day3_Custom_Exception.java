package Excel_practise;

class InsuffuceintBalanceException extends Exception{
	
	public InsuffuceintBalanceException(String msg) {
		super(msg);
	}
	
}


public class Day3_Custom_Exception {
	public static void withdraw(int balance,int amount) 
			throws InsufficientBalanceException {
		
		if(amount>balance)
		{
			throw new InsufficientBalanceException("Low Balance");
		}
		else {
			System.out.println("Withdaw cash");
		}
		
	}
	public static void main(String[] args) {
		
		try {
			withdraw(1000,2000);
		}
		catch (Exception e) {
			System.out.println(e.getMessage());
		}
	
	}
		
	}



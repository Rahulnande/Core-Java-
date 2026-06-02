package Excel_practise;


class invalidpin extends Exception{
	
	public invalidpin(String msg) {
		super(msg);
	}
}

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String msg) {
        super(msg);
    }
}

class BankAccount{
	
	private int pin=123;
	private double balance=1000;
	
	public void validpin(int enterpin) throws invalidpin
	{
		if(pin!=enterpin)
		{
			throw  new invalidpin("eneter correct pin");
		}
	}
	public void withdraw(int enterpin,int amount) throws InsufficientBalanceException  {
		
		try {
			if(pin==enterpin)
			{
				if(amount>balance)
				{
					throw new InsufficientBalanceException("Insufficent balance");
				}
				System.out.println("withdaw amount is"+" "+amount);
				balance-=amount;
				try {
					Thread.sleep(3000);
					System.out.println("withdraw your cash :"+" "+amount);
				}
				catch(Exception e) {
					e.printStackTrace();
				}
				System.out.println(" Bank balance is"+" "+balance);
			}
		}
		catch (Exception e) {
			System.out.println("invalid pin ");
		}
		finally {
			try {
				Thread.sleep(1000);
				System.out.println("Welcome to ATM");
			}
			catch (Exception e) {
				// TODO: handle exception
			}
			
			
		}
		
		
	}
}




public class Day3_exceptionhandling {
	public static void main(String[] args) throws invalidpin, InsufficientBalanceException {
		
		BankAccount bank=new BankAccount();
		bank.validpin(123);
		bank.withdraw(123, 100);
		
	}

}

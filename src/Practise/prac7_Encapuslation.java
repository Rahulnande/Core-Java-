package Practise;
class ATM{
	
	private double balance;
	private double amount;
	
	
	public void setbalance(double balance) {
		this.balance=balance;
	}
	public double getbalance()
	{
		return balance;
	}
	
	public void setamount(double amount) {
		this.amount=amount;
	}
	
	public double getamount()
	{
		return amount;
	}
	public void withdarw(int cash) {
		if(cash>balance)
		{
			System.out.println("Insufficent Balance");
		}
		else {
			balance=balance-cash;
			System.out.println("withdraw your cash"+" "+cash);
			System.out.println(" Available balance is"+" "+balance);
		}
		
	}
	public void Desposite(int cash) {
		if(balance>cash)
		{
			balance+=cash;
			System.out.println("Depsoite is successfully Balance is"+" "+balance);
		}
		else {
			System.out.println("Server down");
		}
	}
}
public class prac7_Encapuslation {
	public static void main(String[] args) {
		ATM atm=new ATM();
		atm.setbalance(1000);
		//System.out.println(atm.getbalance());
		
		atm.withdarw(100);
		atm.Desposite(100);
	}

}

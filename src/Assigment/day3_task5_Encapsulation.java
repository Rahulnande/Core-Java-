package Assigment;


class Bank{
	private double bankbalanace;
	
	
	//set value
	public void deposite(double amount)
	{
		if(amount>0)
		{
			bankbalanace+=amount;
			System.out.println("Amount is deposite"+" "+bankbalanace+" "+"Successfully");
		}
		else {
			System.out.println("Amount is not deposite");
		}
	}
	public void withdraw(double amount)
	{
		if(amount<=bankbalanace)
		{
			bankbalanace-=amount;
			System.out.println("Amount is withdraw"+" "+"Successfully and remaining balance is"+bankbalanace);
		}
		else {
			System.out.println("Amount is not withdraw");
		}
	}
	//get
	public double getBalance()
	{
		return bankbalanace;
	}
	
}
public class day3_task5_Encapsulation {
	public static void main(String[] args) {
		
		Bank b=new Bank();
		b.deposite(1000);
		b.withdraw(500);
		System.out.println(b.getBalance());
		
	}

}

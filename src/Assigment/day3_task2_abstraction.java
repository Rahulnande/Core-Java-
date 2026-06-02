package Assigment;

abstract class Bankaccount{
	
	protected String accountholdername;
	protected double balance;
	
	public Bankaccount(String accountholdername,double balance) {
		
		this.accountholdername=accountholdername;
		this.balance=balance;
		
		
	}
	
	abstract void deposite(double amount);
	abstract void withdraw(double amount);
	
	public void displayBalance() {
		System.out.println(accountholdername+" "+"Balance is"+" "+balance);
		
	}
	
	
}

class Savingaccount extends Bankaccount{
	
	public Savingaccount(String accountholdername,double balance) {
		super(accountholdername, balance);
	}
	
	void deposite(double amount)
	{
		balance+=amount;
		System.out.println("Deposited " + amount + " in Savings Account");
	}
	
	void withdraw(double amount)
	{
		if(amount<=balance)
		{
			balance-=amount;
			System.out.println("withdraw " + amount + " from Savings Account");
			
		}
		else {
			System.out.println("insuffcient balance");
		}
	}
}

public class day3_task2_abstraction {
	public static void main(String[] args) {
		
		Bankaccount b=new Savingaccount("rahul",10000);
		b.displayBalance();
		b.deposite(5000);
		b.displayBalance();
		b.withdraw(1000);
		b.displayBalance();
			
		
		
		
	}

}

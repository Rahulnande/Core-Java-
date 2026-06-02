package Excel_practise;


class payment_system{
	String user;
	
	public void pay(double amount) {
		System.out.println(" Enter Payment"+" "+amount);
	}
	
}
class upi extends payment_system{
	double balance;
	String upi_number;
	
	upi(double balance,String upi_number){
		this.balance=balance;
		this.upi_number=upi_number;
	}
	public void pay(double amount) {
		if(balance>=amount)
		{
			System.out.println("Amount pay from upi id is"+" "+upi_number+" "+"and amount is"+" "+amount);
			balance-=amount;
			System.out.println("Payment succesfully and balance is "+" "+balance);
		}
		else {
			System.out.println("Insufficent Balance");
		}
	}
}
class cridetcard extends payment_system{
	double balance;
	String credit_number;
	
	cridetcard(double balance,String credit_number){
		this.balance=balance;
		this.credit_number=credit_number;
	}
	public void pay(double amount) {
		if(balance>=amount)
		{
			System.out.println("Amount pay from upi id is"+" "+credit_number+" "+"and amount is"+" "+amount);
			balance-=amount;
			System.out.println("Payment succesfully and balance is "+" "+balance);
		}
		else {
			System.out.println("Insufficent Balance");
		}
	}
}
public class Day3_Polymorphism {
	public static void main(String[] args) {
		
		upi payment_with_UPI= new upi(1000,"123");
		payment_with_UPI.pay(100);
		
		System.out.println("=============================");
		cridetcard payment_with_cridetcard= new cridetcard(1000,"12345");
		payment_with_cridetcard.pay(200);
		
	}

}

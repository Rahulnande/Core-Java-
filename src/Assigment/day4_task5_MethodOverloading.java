package Assigment;

class payments{
	public void pay(int amount) {
		System.out.println("Paid in cash "+amount);
	}
	public void pay(double amount) {
		System.out.println("Paid with UPI "+amount);
	}
	public void pay(String creditcardnumber,double amount) {
		System.out.println("Paid with creditcardnumber "+creditcardnumber+" :"+amount);
	}
}
public class day4_task5_MethodOverloading {
	public static void main(String[] args) {
		payments p=new payments();
		p.pay(1000);
		p.pay(1000.0);
		p.pay("12345", 1000.0);
	}

}

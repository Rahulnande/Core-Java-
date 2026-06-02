package oops;

class ATM{
	private double money;
	
	public void withdraw()
	{
		System.out.println("Withdraw your cash");
	}
	
	public void setmoney(double money)
	{
		this.money=money;
		
	}
	public double getmoney() {
		return money;
	}
}

public class prac5_day1_encapsulation {
	public static void main(String[] args) {
		
		ATM atm=new ATM();
		atm.setmoney(1000);
		System.out.println(atm.getmoney());
		atm.withdraw();
	}

}

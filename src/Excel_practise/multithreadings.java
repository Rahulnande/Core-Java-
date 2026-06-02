package Excel_practise;


class bankaccounts{
	int balance=1000;
	synchronized void withdraw(String User,int amount) {
		System.out.println("withdraw is in Processing.........");
		if(amount<balance)
		{
			try {
			Thread.sleep(3000);
		}
			catch (Exception e) {
				System.out.println("Network Error");
			}
			System.out.println("take you amount :"+" "+amount);
			balance-=amount;
		}
		else {
			System.out.println("Insufficent Balance");
		}
		
	}
	 void displayBalance()
	{
		System.out.println("remaining Balance is"+" "+balance);
	}
}
public class multithreadings {
	public static void main(String[] args) throws InterruptedException {
		
		bankaccounts bank=new bankaccounts();
		Runnable r1=()->{
			bank.withdraw("Rahul", 500);
			bank.displayBalance();
		};
		
		Runnable r2=()->{
			bank.withdraw("kajal", 100);
			bank.displayBalance();
		};
		
		Thread t1=new Thread(r1,"Thread-1");
		t1.start();
		t1.join();
		
		try {
			System.out.println(" secound withdraw is in processing....... ");
			Thread.sleep(2000);
			Thread t2=new Thread(r2,"Thread-2");
			t2.start();
			t2.join();
		}
		catch(Exception e){
			System.out.println("Network Error");
		}
		
		
	
	}

}

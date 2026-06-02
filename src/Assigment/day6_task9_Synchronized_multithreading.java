package Assigment;

class canarabank{
	int balance=1000;
	
	
	//Synchronized method
	synchronized void withdraw(String user,int amount){
		if(balance>=amount)
		{
			System.out.println(user+" "+"user amounr is "+" "+amount);
			balance=balance-amount;
			System.out.println(user+" "+"balance amounr is "+" "+balance);
			
		}
		else {
			System.out.println(user+" "+"user amounr is insuffcient ");
		}
		
	}
	
	//Synchronized block
	
	public void deposite(String user,int amount) {
		synchronized (this) {
			if(balance>=amount)
			{
				System.out.println(user+" "+"user  deposite amounr is "+" "+amount);
				balance+=amount;
				System.out.println(user+" "+"balance amount is "+" "+balance);
				
			}
			else {
				System.out.println(user+" "+"user amounr is insuffcient ");
			}
			
		}
		
		 
	}
	/// static Synchronized
	
	static synchronized void bankinfo()
	{
		System.out.println("Bank Info: Secure Transactions");
	}
}

public class day6_task9_Synchronized_multithreading {
	public static void main(String[] args) {
		
		canarabank c=new canarabank();
		
		 Thread t1 = new Thread(() -> {
	            c.withdraw("Rahul", 700);
	        });
		 try {
			t1.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
		 Thread t2=new Thread(() -> {
			 c.deposite("Akash", 100);
		 });
		 
		 Thread t3=new Thread(()->{
			 c.bankinfo();
			
		 });
		 
		 
		 
		 
		 t1.start();
		 t2.start();
		 t3.start();
		
		
		
	}

}

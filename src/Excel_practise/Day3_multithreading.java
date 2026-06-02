package Excel_practise;

class Bankacounts{
	
	private double balance=1000;
	
	public synchronized void withdraw(String username,double amount) {
		
		System.out.println("Enter your withdraw amount"+" "+amount);
		try {
			System.out.println("withdraw is in procesing.......");
			Thread.sleep(3000);
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		if(balance>=amount)
		{
			
			System.out.println("withdraw your amount"+" "+amount);
			balance-=amount;
			System.out.println("Balance remaining"+" "+balance);
		}
		else {
			System.out.println("Insuffienct amount");
		}
		
		
	}
   public synchronized void deposite(String username,double amount) {
		
		   System.out.println("Enter your withdraw deposite"+" "+amount);
		   try {
				System.out.println("deposite is in procesing.......");
				Thread.sleep(3000);
				
			}
		   catch (Exception e) {
				e.printStackTrace();
			}
		
			
			System.out.println("deposite your amount"+" "+amount);
			balance+=amount;
			System.out.println("Balance remaining"+" "+balance);
		
		
		
		
	}
	
	
}

class User extends Thread{
	 private Bankacounts account;

	    User(Bankacounts account2, String username) {
	        this.account = account2;
	        this.setName(username); // set thread name
	    }
	    
	    @Override
	    public void run() {
	    	
	    	System.out.println(getName()+" "+"started transaction");
	    	 account.withdraw(getName(), 300);
	    	 account.deposite(getName(), 1000);
	         System.out.println(getName() + " completed transaction\n");

	    	 
	    }
	
	
}

public class Day3_multithreading {
	public static void main(String[] args) throws InterruptedException {
		
		Bankacounts account = new Bankacounts();//id=27
		
		 User u1 = new User(account, "Rahul");
	       User u2 = new User(account, "Amit");
	       
	       System.out.println("Thread 1: " + u1.getName());
	        System.out.println("Thread 2: " + u2.getName());
	        
	        u1.start();
	        u2.start();
	        
	        System.out.println("u1 alive: " + u1.isAlive());
	        System.out.println("u2 alive: " + u2.isAlive());
	        
	        u1.join();
	        u2.join();
	        
	        System.out.println("All transactions completed");
		
	}

}

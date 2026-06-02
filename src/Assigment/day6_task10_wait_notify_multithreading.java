package Assigment;

import java.beans.Customizer;

class Hotel{
	 boolean foodready=false;
	 
	synchronized void order(){
		if(!foodready)
		{
			System.out.println("Customer is waiting for food...");
			try {
				wait();
			}
			catch (Exception e) {
				//System.out.println("wait food is cooking");
			}
		}
		System.out.println("customer get food");
	}
	
	synchronized void makefood()
	{
		System.out.println("Cook is preparing food...");
		foodready=true;
		notify();
	}
	
	
}

public class day6_task10_wait_notify_multithreading {
	public static void main(String[] args) {
		
		Hotel h=new Hotel();
		
		Thread customerorder=new Thread(()->{
			h.order();
		});
		Thread cook = new Thread(() -> {
            try { Thread.sleep(3000); } catch (Exception e) {}
            h.makefood();
        });
		
		customerorder.start();
		cook.start();
	}
	

}

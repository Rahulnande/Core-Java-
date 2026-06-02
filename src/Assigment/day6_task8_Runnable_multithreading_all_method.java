package Assigment;

//setname ,getname,Priority,sleep,yeild,
class mobiles implements Runnable{
	
	public void run(){
		for(int i=0;i<=2;i++)
		{
			
			System.out.println("Running"+" "+Thread.currentThread().getName()+" "+i+" "+Thread.currentThread().getPriority());
			Thread.yield();
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
		
		
	}
}
public class day6_task8_Runnable_multithreading_all_method {
	public static void main(String[] args) throws Exception {
		
		mobiles m=new mobiles();
		mobiles m2=new mobiles();
		mobiles m3=new mobiles();

		
		Thread t=new Thread(m);
		
		t.setPriority(Thread.MIN_PRIORITY);
		t.setName("child class1");
		t.start();
		t.join();
		
		Thread t2=new Thread(m2);
		
		t2.setPriority(Thread.MAX_PRIORITY);
		t2.setName("child class2");
		t2.start();
		t2.join();
		
		Thread t3=new Thread(m3);
	
		t3.setPriority(Thread.NORM_PRIORITY);
		t3.setName("child class3");
		t3.start();
		t3.join();
		
		for(int i=0;i<=10;i++)
		{
			System.out.println("Running"+" "+Thread.currentThread().getName()+i);
		}
	}

}

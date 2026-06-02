package Practise;

class Download implements Runnable{
	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName());
		System.out.println("movie downloding....");
		
	}
	public synchronized  void ticket(int price) {
		
		if(price==100)
		{
			System.out.println("ticket book succesfully");
			
		}
		else {
			System.out.println("not booked");
		}
		
	}
}
class Music implements Runnable{
	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName());
		System.out.println("play the music...");
		
	}
	
}

public class prac12_multithreading {
	public static void main(String[] args) throws InterruptedException {
		
		Thread t1=new Thread(new Download());
		Thread t2=new Thread(new Music());
		
		t1.setName("KGF Movie");
		//t1.sleep(3000);
		t1.start();
		t1.join();
		t2.setName("Thodi der");
		t2.sleep(3000);
		t2.start();
	}
}

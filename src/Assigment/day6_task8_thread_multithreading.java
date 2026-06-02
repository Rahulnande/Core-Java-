package Assigment;


class mobile extends Thread{
	public void run(){
		for(int i=0;i<=10;i++)
		{
			System.out.println("thread-0 created"+i);
		}
		
	}
}
public class day6_task8_thread_multithreading {
	public static void main(String[] args) {
		
		mobile m=new mobile();
		m.start();
		
		for(int i=0;i<=10;i++)
		{
			System.out.println("main thread is running"+ i);
		}
		
		
		
	}

}

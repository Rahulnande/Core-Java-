package practical;

import practical.employee;


import java.util.*;

class test extends Thread{
	
	public void run() {
		System.out.print("new thread create :-"+" ");
		Thread.currentThread().setName("rahul thread-1");
		Thread.currentThread().getPriority();
		System.out.println(getName());
	}
	
}
class test1 extends Thread{
	
	public void run() {
		System.out.print("new thread create :-"+" ");
		Thread.currentThread().setName("akash thread-2");
		Thread.currentThread().getPriority();
		System.out.println(getName());
	}
	
}
class test2 extends Thread{
	
	public void run() {
		System.out.print("new thread create :-"+" ");
		Thread.currentThread().setName("akshay thread-3");
		Thread.currentThread().getPriority();
		System.out.println(getName());
	}
	
}

public class practise {
		public static void main(String[] args) throws Exception {
//			System.out.println("hiii");
//			System.out.println(Thread.currentThread().getName());
//			Thread.currentThread().setName("Rahul");
//			System.out.println(Thread.currentThread().getName());
//			System.out.println(10/0);
			
			System.out.println(Thread.currentThread().getPriority());
			test t=new test();
			t.setPriority(1);
			t.start();
			
			test1 t2=new test1();
			t2.setPriority(10);
			t2.start();
			
			test2 t3=new test2();
			t3.setPriority(5);
			t3.start();
			
			
		
}
}
		
		
		
	
		
		
		
		
		
		
		
		
		
		
		
		
		
//		
//		bankaccounts bank=new bankaccounts();
//		
//		Thread t1=new Thread(()->{
//			bank.withdraw(200);
//			
//			
//		});
//	
//		
//		Thread t2=new Thread(()->{
//			
//			System.out.println("===check balance====");
//			try {
//				Thread.sleep(3000);
//				System.out.println(" wait for balance inquery ");
//			}
//			catch (Exception e) {
//				System.out.println("Server down");
//			}
//			bank.checkbalance();
//		});
//		
//		t1.start();
//		t1.join();
//		t2.start();
//		
		

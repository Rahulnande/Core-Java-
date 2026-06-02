package Practise;

abstract class phones{
	 abstract void call();
	 
	 public void message() {
		System.out.println("calling process");
	}
}
class androidphones extends phones{
	public void call() {
		System.out.println("android call from internet");
	}
}
class iphones extends phones{
	public void call() {
		System.out.println("iphone call from wp");
	}
}

public class prac_10_abstraction {
	public static void main(String[] args) {
		phones p=new iphones();
		p.message();
		p.call();
		
	}

}

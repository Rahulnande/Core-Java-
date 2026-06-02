package oops;

class car{
	public void tier() {
		System.out.println("car has 4 tier");
	}
	
}
class bike extends car{
	public void tier() {
		System.out.println("bike has 2 tier");
	}
}
public class prac11_day2_polymorphism_methodoverriding {
	public static void main(String[] args) {
		car c=new bike();
		c.tier();
	}

}

package Assigment;

abstract class payment{
	abstract void pay(int amount);
}
class creditcard extends payment{
	public void pay(int amount) {
		System.out.println(amount+" "+"paid"+" "+"from creditcard");
	}
}
class debitecard extends payment{
	public void pay(int amount) {
		System.out.println(amount+" "+"paid"+" "+"from debitecard");
	}
}

public class day3_task1_polymorphism_methodoverriding {
	public static void main(String[] args) {
		
		payment p=new creditcard();
		p.pay(200);
		
		
		System.out.println("==================================");
		payment q=new debitecard();
		q.pay(100);
		
		debitecard n=new debitecard();
		n.pay(900);
		
		
	
	}
	

}

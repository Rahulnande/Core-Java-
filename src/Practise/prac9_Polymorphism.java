package Practise;
class phone{
	public void call() {
		System.out.println("call with normal call");
	}
}
class androidphone extends phone{
	public void call() {
		System.out.println("androidphone call with internet");
	}
	
}
class iphone extends phone{
	public void call() {
		System.out.println("iphone call with internet");
	}
	
}
public class prac9_Polymorphism {
	public static void main(String[] args) {
		  phone p=new androidphone();
		  p.call();
		  
		  phone i=new iphone();
		  i.call();
	}

}

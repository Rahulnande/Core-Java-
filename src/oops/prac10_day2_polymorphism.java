package oops;
class TCS{
	public void company () {
		System.out.println("MNC company");
	}
}
class B2W extends TCS{
	public void company () {
		System.out.println("private company");
	}
	
}
class Allied extends TCS{
	public void company () {
		System.out.println("Service company");
	}
	
}
public class prac10_day2_polymorphism {
	public static void main(String[] args) {
		TCS t=new Allied();
		t.company();
		
		System.out.println("======================");
		
		TCS m=new B2W();
		m.company();
		
		System.out.println("======================");
		
		TCS m1=new TCS();
		m1.company();
	}

}

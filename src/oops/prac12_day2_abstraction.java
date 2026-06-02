package oops;

abstract class bus{
	abstract void run();
	void speed() {
		System.out.println(" bus speed is high then all vechile");
	}
}
 class truck extends bus{
	void run()
	{
		System.out.println("truck speed is normal");
	}
}
class riksha extends bus{
	void run() {
		System.out.println("riksha speed is normal");
	}
}
public class prac12_day2_abstraction {
	public static void main(String[] args) {
		bus b=new riksha();
		b.run();
		b.speed();
		
		System.out.println("==========================");
		
		bus c=new truck();
		c.run();
		c.speed();
				
	}

}

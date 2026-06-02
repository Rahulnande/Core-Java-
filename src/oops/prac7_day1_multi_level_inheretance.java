package oops;
class Animal{
	void eat()
	{
		System.out.println("animal is eating");
	}
	
}
class dog extends Animal{
	void bark()
	{
		System.out.println("dog is barking bow bow");
	}
}
class lion extends dog{
	void shouting()
	{
		System.out.println("lion is shounting ");
	}
	
}
public class prac7_day1_multi_level_inheretance {
	
	public static void main(String[] args) {
		lion l=new lion();
		l.eat();
		l.bark();
		l.shouting();
	}

}

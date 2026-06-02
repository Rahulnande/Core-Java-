package Practise;

class Animal{
	public void bark() {
		System.out.println(" Animal Bark loudly");
	}
	
	public void eat() {
		System.out.println(" Animal eat grass");
	}
	
}
class Dog extends Animal{
	public void bark() {
		System.out.println(" dog bark BOW BOW");
	}
	
}
class Cat extends Dog{
	public void bark() {
		System.out.println(" cat bark meo meo");
	}

}
interface youtube{
	abstract void play();
}
class music implements youtube{
	public void play()
	{
		System.out.println("Play the music");
	}
}
class movie implements youtube{
	public void play()
	{
		System.out.println("Play the movie");
	}
}

public class prac8_Inheritance {
	public static void main(String[] args) {
		
		Animal a=new Cat();
		a.bark();
		a.eat();
		
		System.out.println("====multiple inhertitance");
		
		youtube y=new music();
		y.play();
		
		youtube m=new movie();
		m.play();
			
			
		
		
	}

}

package Excel_practise;


class Singleton{
	
	private static Singleton obj;
	
	private Singleton() {}
	
	public static synchronized  Singleton getInstance() {
		
		if(obj==null)
		{
			obj=new Singleton();
		}
		return obj;
		
		
		
	}
}
public class Day5_Singleton_Designpattern {
	public static void main(String[] args) {
		
		Singleton s1=Singleton.getInstance();
		System.out.println(s1.hashCode());
		Singleton s2=Singleton.getInstance();
		System.out.println(s2.hashCode());
		
		System.out.println(s1==s2);
	}

}

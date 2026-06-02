package Excel_practise;

import java.lang.reflect.*;

class myreflect{
	
	private String name="rahul";
	
	public void display() {
		System.out.println("Nande");
	}
	
	
}

public class Day5_Reflection {
	public static void main(String[] args) throws Exception {
		
		myreflect m=new myreflect();
		
		Class c=m.getClass();
		
		Field f=m.getClass().getDeclaredField("name");
			f.setAccessible(true);
			
			System.out.println(f.get(m));
			
		Method mi=m.getClass().getMethod("display");
		mi.invoke(m);
		
		
		
		
		
			
		
	
		
	}

}

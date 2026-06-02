package Practise;

class statcicmemebers{
	static int salary=100;
	static String name="Rahul";
	
	
	static public void display()
	{
		System.out.println(name+" "+salary);
	}
	static {
		   String company_name="B2W infotech";
				
		System.out.println(company_name);
	}
	static {
		   
				
		System.out.println("welcome");
	}
	
	
	
}
public class prac4_Static_Variable_Methods_block {
	public static void main(String[] args) {
		
		statcicmemebers.display();
		
		System.out.println("===========================================");
		statcicmemebers s=new statcicmemebers();
		s.display();
		
		
		
		
	}

}

package Practise;

class nonstaticmember{
	
	String name;
	String surname;
	double salary;
	
	public nonstaticmember(String name,String surname,double salary) {
		this.name=name;
		this.surname=surname;
		this.salary=salary;
	}
	
	public void Display() {
		System.out.println(name+" "+surname+" "+salary);
	}
	
	{
		System.out.println("Wlecome to my Company");
	}

}
public class prac5_NonStatic_variable_method_block {
	public static void main(String[] args) {
		
		nonstaticmember n=new nonstaticmember("rahul", "nande",1000);
		System.out.println(n.name+" "+n.surname+" "+n.salary);
		
		
	}

}

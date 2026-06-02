package oops;

class students{
	String name;
	int age;
	double salary;
	
	public students(String name,int age,double salary) {
		this.name=name;
		this.age=age;
		this.salary=salary;
		
	}
	
}
public class prac2_day1_constructor {
	public static void main(String[] args) {
		
		students std=new students("Rahul", 28, 20.0);
		System.out.println(std.name);
		System.out.println(std.age);
		System.out.println(std.salary);
		
		
	}

}

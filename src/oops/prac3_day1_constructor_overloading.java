package oops;
class studentss{
	String name;
	int age;
	double salary;
	
	public studentss(String name,int age) {
		this.name=name;
		this.age=age;
		
		
	}
	public studentss(double salary)
	{
		this.salary=salary;
	}
	
}
public class prac3_day1_constructor_overloading {
	public static void main(String[] args) {
		studentss std=new studentss("rahul",28);
		studentss std2=new studentss(30.0);
		System.out.println(std.name);
		System.out.println(std.age);
		System.out.println(std2.salary);
	}

}

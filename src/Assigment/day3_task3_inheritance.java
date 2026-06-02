package Assigment;

class Employee{
	String name;
	double salary;
	
	public Employee(String name,double salary) {
		this.name=name;
		this.salary=salary;
		
	}
	public void display() {
		System.out.println(name+" "+"salary is"+salary);
	}
}
class Manager extends Employee{
	double bonus;
	
	Manager(String name,double salary,double bonus)
	{
		super(name, salary);
		this.bonus=bonus;
	}
	public void display() {
		System.out.println(name+" "+"salary is"+" "+salary+" "+"and Bouns is"+bonus);
	}
	
}

public class day3_task3_inheritance {
	public static void main(String[] args) {
		Employee e=new Manager("rahul", 10000, 1000);
		e.display();
	}

}

package oops;


class student{
	String name;
	int age;
	
	public void display() {
		System.out.println("name is :"+ name+" and age is : "+age);
		
	}
}
public class prac1_day1_create_class_object {
	public static void main(String[] args) {
		student std=new student();
		std.name="rahul";
		std.age=28;
		std.display();
		
		//System.out.println(std.name);
		
	}

}

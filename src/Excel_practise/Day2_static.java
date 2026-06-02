package Excel_practise;


class company{
	static String company_name="B2W";
	String Empname;
	int salary;
	
	public company(String Empname,int salary) {
		this.Empname=Empname;
		this.salary=salary;
	}
	public void display() {
		System.out.println(company_name+" "+" Employee name is"+" "+Empname+" "+"and salary is"+" "+salary);
	}
	static {
		System.out.println("first block execute");
	}
	
	
}
public class Day2_static {
	public static void main(String[] args) {
		company c=new company("Rahul", 2000);
		c.display();
		
		company c1=new company("kajal", 3000);
		c1.display();
		
		System.out.println(company.company_name);
	}

}

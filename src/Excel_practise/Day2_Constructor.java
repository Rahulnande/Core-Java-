package Excel_practise;

class Students{
	
	String name;
	int rollno;
	double marks;
	
	Students(String name,int rollno,double marks)
	{
		this.name=name;
		this.rollno=rollno;
		this.marks=marks;
		
	}
	public void displaystudentrecords() {
		System.out.println(name+" "+rollno+" "+marks);
	}
}

public class Day2_Constructor {
	
	public static void main(String[] args) {
		
		Students std=new Students("Rahul",1,75.0);
		std.displaystudentrecords();
	}

}

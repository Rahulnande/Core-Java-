
package Excel_practise;

class Studentss{
	
	String name;
	int rollno;
	double marks;
	
	Studentss(String name)
	{
		this.name=name;
		
	}
	Studentss(String name,int rollno)
	{
		this.name=name;
		this.rollno=rollno;
	
		
	}
	Studentss(String name,int rollno,double marks)
	{
		this.name=name;
		this.rollno=rollno;
		this.marks=marks;
		
	}

	public void displaystudentrecords() {
		System.out.println(name+" "+rollno+" "+marks);
	}
}



public class Day2_Constructor_overloading {
 public static void main(String[] args) {
		
		Studentss std1=new Studentss("Rahul");
		std1.displaystudentrecords();
		
		Studentss std2=new Studentss("Akash",12);
		std2.displaystudentrecords();
		
		Studentss std3=new Studentss("Akshay",10,10.0);
		std3.displaystudentrecords();
	}
}

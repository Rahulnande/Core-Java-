package Excel_practise;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Mycompany implements Serializable{
	String empname;
	int salary;
	
	Mycompany(String empname,int salary)
	{
		this.empname=empname;
		this.salary=salary;
	}
}

public class Day3_Serialization {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		
		Mycompany company=new Mycompany("Rahul",1000);
		
		FileOutputStream fos=new FileOutputStream("mycompany.txt");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		
		oos.writeObject(company);
		
		oos.close();
		fos.close();
		
		System.out.println("Object Serializable");
		
		
		FileInputStream fis=new FileInputStream("mycompany.txt");
		ObjectInputStream ois=new ObjectInputStream(fis);
		
		Mycompany m=(Mycompany)ois.readObject();
		
		oos.close();
		fos.close();
		
		System.out.println("name is"+" "+m.empname+" "+"salary is"+" "+m.salary);
		
		
	}

}

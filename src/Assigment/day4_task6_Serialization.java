package Assigment;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employe implements Serializable{
	
	
	String name;
	int age;
	
	Employe(String name,int age)
	{
		this.name=name;
		this.age=age;
		
	}
	
	
	
	
}

public class day4_task6_Serialization {
	public static void main(String[] args) throws Exception {
		Employe emp=new Employe("rahul", 27);
		FileOutputStream fos=new FileOutputStream("Employee.txt");
		ObjectOutputStream oop=new ObjectOutputStream(fos);
		oop.writeObject(emp);
		System.out.println("Object Serialized Successfully");
		
		oop.close();
		fos.close();
		
		
	}

}


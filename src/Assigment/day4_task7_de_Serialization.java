package Assigment;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.Serializable;


public class day4_task7_de_Serialization {
	public static void main(String[] args) throws Exception{
		FileInputStream fis=new FileInputStream("Employee.txt");
		ObjectInputStream  ois=new ObjectInputStream(fis);
		
		Employe e=(Employe)ois.readObject();
		System.out.println(e.name + " " + e.age);
		fis.close();
		ois.close();
	}

}

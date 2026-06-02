package Interface;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;


class student{
	int id;
	String name;
	public student(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
}
//class comparator implements Comparator<student>
//{
//
//	@Override
//	public int compare(student o1, student o2) {
//		
//		return o1.id-o2.id;
//	}
//	
//}
public class practise {

	public static void main(String[] args) {
		
	ArrayList<student> list=new ArrayList<student>();
	
	list.add(new student(2, "akash"));
	list.add(new student(1, "rahul"));
	list.add(new student(3, "nande"));
	
//	Collections.sort(list,(s1,s2)->Integer.compare(s1.id, s2.id));
	
	Collections.sort(list,(s1,s2)->s1.name.compareTo(s2.name));
	
	
	for (student student : list) {
		System.out.println(student.id+" "+student.name);
	}
	}

	
}


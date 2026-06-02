package Comparator_Comparable;

import java.util.ArrayList;
import java.util.Collections;

class Students implements Comparable<Students>
{
	int id;
	String name;
	
	public Students(int id, String name) {
		
		this.id = id;
		this.name = name;
	}


	@Override
	public int compareTo(Students o) {
		
		return this.name.compareTo(o.name);
	}


	@Override
	public String toString() {
		return "Students [id=" + id + ", name=" + name + "]";
	}
	

}
public class Comparable_example {
	public static void main(String[] args) {
		
		ArrayList<Students> list=new ArrayList<Students>();
		
		list.add(new Students(3, "mkash"));
		list.add(new Students(1, "nman"));
		list.add(new Students(2, "akshay"));
		
		Collections.sort(list);
		
		System.out.println(list);


		
		
	}

}

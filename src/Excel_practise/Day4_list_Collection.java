package Excel_practise;

import java.security.PublicKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Stack;
import java.util.Vector;
import java.util.*;

class Shoppingcart{
	
	ArrayList<String>a= new ArrayList<>();
	
	public void add(String item) {
		a.add(item);
		System.out.println("Item is Adding :"+" "+item);
	}
	
	public void atindex(int index,String item) {
		a.add(index,item);
		System.out.println("Add Item at Indx position :"+" "+index);
	}
	
	public void get(int item) {
		
		System.out.println("get Item from Indx position :"+" "+a.get(item));
	}
	
	public void set(int index,String item) {
		a.set(index, item);
		System.out.println("Updated index " + index + " to " + item);

	}
	
	public void remove(int index) {
		
		System.out.println("Remove item from index position " + index );
		a.remove(index);

	}
	

	public void display() {
		
		Iterator i=a.iterator();
		
		while(i.hasNext())
		{
			System.out.println(i.next());
		}
		//System.out.println("Display all item"+a);
		
		System.out.println("====");
		
		ListIterator l=a.listIterator();
		
		while(l.hasPrevious())
		{
			System.out.println(l.previous());
		}
		System.out.println("====");
		
		
		

	}
//	public void clearcart() {
//	
//	a.clear();
//	System.out.println("clear all item");
//
//}

	
	
	
	
}



public class Day4_list_Collection {
	public static void main(String[] args) {
		
		Shoppingcart shoping= new Shoppingcart();
		
		shoping.add("Shirt");
		shoping.add("jeans");
		shoping.add("watch");
		shoping.add("shoes");
		System.out.println();
		
		System.out.println("====item add at index position==========");
		shoping.atindex(0, "Bag");
		
		System.out.println();
		
		System.out.println("====Get item ==========");
		shoping.get(1);
		System.out.println();
		
		System.out.println("====Update item ==========");
		shoping.set(0,"Shopping Bag");
		System.out.println();
		
		System.out.println("====Remove item ==========");
		shoping.remove(3);
		System.out.println();
		
//		System.out.println("====clear all item ==========");
//		shoping.clearcart();
		
		System.out.println("====Display item ==========");
		shoping.display();
		System.out.println();
		
//		for(String obj:shoping.a)
//		{
//			System.out.println(obj);
//		}
//		
		
		
		LinkedList l= new LinkedList<>();
		
		l.add("rahul");
		l.add(1);
		l.add(null);
		l.add(true);
		l.add('R');
		
		System.out.println(l);
		
		Vector v= new Vector<>();
		
		v.add("rahul");
		v.add(1);
		v.add(null);
		v.add(true);
		v.add('R');
		
		System.out.println(v);
		
		Stack s=new Stack<>();  //lifo

		s.add("rahul");
		s.add(1);
		s.add(null);
		s.add(true);
		s.add('R');
		
		System.out.println(s);
		System.out.println(s.peek());
		System.out.println(s);
		System.out.println(s.pop());
		System.out.println(s);
		
		
		
		
		
		
		
	}

}

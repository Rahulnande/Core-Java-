package Excel_practise;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.*;

public class Day4_set_collection {
	public static void main(String[] args) {
		
		HashSet s=new HashSet();
		
		s.add("Rahul");
		s.add("nande");
		s.add(123);
		s.add(123);
		
		System.out.println(s);
	
		s.remove("nande");
	System.out.println(s);
//		
    s.contains("Rahul");
	System.out.println(s);
	
	
	LinkedHashSet set = new LinkedHashSet();
  	
	set.add("Rahul");
    set.add("Amit");
    set.add(1);
    set.add(null);
    set.add(true);
    
	System.out.println(set);
	System.out.println(set.contains("Rahul"));
	System.out.println(set.remove(null));
	set.clear();
	System.out.println(set);
	
	TreeSet tree=new TreeSet<>();
	tree.add("Rahul");
	tree.add("Amit");
//	tree.add(1);
//	tree.add(null);
//	tree.add(true);
	
	System.out.println(tree);


}
}
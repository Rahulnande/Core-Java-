package Collection;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class AttendanceSystem {
	public static void main(String[] args) {
		
		  // ===== LIST (All Students) =====
		List<String> student=new ArrayList<String>();
		
		student.add("Rahul");
		student.add("akash");
		student.add("Rahul");
		student.add("kajal");
		student.add("rohit");
		
		System.out.println("LIST (All Students)"+" "+student);
		
		  // ===== SET (Unique Students) =====
		
		Set<String> set=new HashSet<>(student);
		for (String string : set) {
			System.out.println(string);
		}
		
		 // ===== MAP (Roll No -> Name) =====
		Map<Integer, String> map=new HashMap<Integer, String>();
		map.put(1, "Rahul");
		map.put(2, "akash");
		map.put(3, "kajal");
		map.put(4, "Rohit");
		
		System.out.println("MAP (Roll No -> Name)"+" "+map);
		
		
	  
	}

}

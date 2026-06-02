package Excel_practise;

import java.util.*;

public class Day4_Map {
	public static void main(String[] args) {
		
		Map m=new HashMap<>();
		
		m.put(1, "Rahul");
		m.put(2, null);
		m.put(3, true);
		m.put(4, 1);
		m.put(5, 10.0);
		
		System.out.println(m);
		System.out.println(m.containsKey(1));
		System.out.println(m.containsValue(1));
		System.out.println(m.get(1));
		System.out.println(m.keySet());
		System.out.println(m.values());
		System.out.println(m.entrySet());
		System.out.println(m.size());
		System.out.println(m.remove(1));
		System.out.println(m);
		System.out.println("=======LinkedHashMap========");
		
		
		LinkedHashMap l=new LinkedHashMap<>();
		l.put(1, "Rahul");
		l.put(2, null);
		l.put(3, true);
		l.put(4, 1);
		l.put(5, 10.0);
		System.out.println(l);
		System.out.println(l.entrySet());
		System.out.println(l.get(1));
		System.out.println(l.values());
		
		
		System.out.println("=======TreeMap========");
		
		TreeMap t=new TreeMap<>();
		t.put(1, "Rahul");
		t.put(2, null);
		t.put(3, true);
		t.put(4, 1);
		t.put(5, 10.0);
		System.out.println(t);
	}

}

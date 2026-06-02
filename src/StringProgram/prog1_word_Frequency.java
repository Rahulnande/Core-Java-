package StringProgram;

import java.util.HashMap;

public class prog1_word_Frequency {
	public static void main(String[] args) {
		String s="java is best java is best";
		String m[]=s.toLowerCase().split(" ");
		
		HashMap<String, Integer> map=new HashMap<>();
		for(String n:m)
		{
			map.put(n, map.getOrDefault(n, 0)+1);
		}
		System.out.println(map);
	}

}

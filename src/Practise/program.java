package Practise;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class program {
	public static void main(String[] args) {
		String s="Java is easy";
		String [] m=s.toLowerCase().split(" ");
		
		for(String map: m)
		{
			for (int i = map.length()-1; i>=0; i--) {
				System.out.print(map.charAt(i)+" ");
			}
		}
		
	}
	

}

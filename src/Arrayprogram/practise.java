package Arrayprogram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class practise {
	public static void main(String[] args) {
	
		
			String str="aabbcde";
			String []c=str.split("");
			Set<String> s=new  LinkedHashSet<String>();
			
			for(String d :c)
			{
				s.add(d);
			}
			System.out.println(s);
		
	
	}
	


}

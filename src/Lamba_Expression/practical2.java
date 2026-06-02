package Lamba_Expression;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class practical2 {
	public static void main(String[] args) {
		
		List<Integer> l=Arrays.asList(1,3,6,2,8,7);
		
		Collections.sort(l,(a,b)->b-a);
		
		System.out.println("====descending order====");
		System.out.println(l);
	}

}

package Arrayprogram;

import java.util.HashMap;

public class prog6_findoccurence {
	public static void main(String[] args) {
		int arr[]= {1,4,6,7,3,8,5,1,4,6,7,3,8,5};
		
		HashMap<Integer,Integer> map=new HashMap<>();
		
		for(Integer n:arr)
		{
			map.put(n, map.getOrDefault(n, 0)+1);
		}
		System.out.println(map);

	}

}

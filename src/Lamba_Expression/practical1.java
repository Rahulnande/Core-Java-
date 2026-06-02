package Lamba_Expression;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

interface Square{
	int findsquare(int a);
	
}
interface evenorodd{
	String evenodd(int a);
}

interface maximum{
	int max(int a,int b);
}
interface Length{
	int findLength(String s);
}
interface upercase{
	String convertupper(String u);
}

public class practical1  {
	public static void main(String[] args) {
		
	  Square s=a->a*a;
	  System.out.println(s.findsquare(9));
	  
	  System.out.println("=====even or odd========");
	  
	  evenorodd e=a->(a%2==0)?"Even":"Odd";
	  
	  System.out.println(e.evenodd(2));
	  
	  System.out.println("===maximum=======");
	  
	  maximum m=(a, b)->(a>b)?a:b;
	  System.out.println(m.max(10, 1));
	  
	  System.out.println("===find length======");
	  Length l = p -> p.length();
	  System.out.println(l.findLength("Rahul"));
	  
	  upercase uper=u->u.toUpperCase();
	  
	  System.out.println("===upercase======");
	  System.out.println(uper.convertupper("rahul"));
	  
	}
}

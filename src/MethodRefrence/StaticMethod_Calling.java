package MethodRefrence;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class StaticMethod_Calling {
	
	public static void name(String n) {
		System.out.println(n);
	}
	static void sqaure(int n)
	{
		System.out.println(n*n);
	}
	void print(String msg) {
		System.out.println(msg);
	}
	
	StaticMethod_Calling(){
		System.out.println("hello....constructor");
	}
	public static void main(String[] args) {
		
		String [] s= {"Geek1", "Geek2", "Geek3"};
		
		List<Integer> list=Arrays.asList(1,2,3);
		
		StaticMethod_Calling s1=new StaticMethod_Calling();
		List<String> l1=Arrays.asList("Rahul","Akash","aman");
		
		
		Arrays.stream(s).forEach(StaticMethod_Calling::name);
		System.out.println("========");
		list.forEach(StaticMethod_Calling::sqaure);
		System.out.println("========");
		l1.forEach(s1::print);
		System.out.println("=====");
		l1.stream().map(String::toUpperCase).forEach(System.out::println);
		System.out.println("==========");
		Supplier<StaticMethod_Calling>s3=StaticMethod_Calling::new;
		s3.get();
	}

}

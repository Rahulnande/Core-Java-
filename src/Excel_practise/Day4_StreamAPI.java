package Excel_practise;

import java.io.ObjectInputStream.GetField;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class Day4_StreamAPI {
	public static void main(String[] args) {
		
	List<Integer> list=Arrays.asList(1,2,3,4,5,6,9,9,6);
	list.stream().forEach(System.out::println);
	
	Set<Integer> set=list.stream().collect(Collectors.toSet());
	System.out.println(set);
	
	System.out.println("===Print even numbers====");
	
	list.stream().filter(x->x%2==0).forEach(System.out::println);;
	System.out.println("===greater then 5=======");
	list.stream().filter(x->x>5).forEach(System.out::println);
	
	
	System.out.println("===Count total elements=====");
	
	long count=list.stream().count();
	System.out.println(count);
	
	System.out.println("==Count even numbers==");
	
	long counteven=list.stream().filter(x->x%2==0).count();
	System.out.println(counteven);
	
	System.out.println("===Convert to uppercase====");
	
	List<String> uper=Arrays.asList("kajal","Rahul","Nande");
	 
	//Stream<Object> touper=uper.stream().map(e->e.toUpperCase());
	
	uper.stream().map(e->e.toUpperCase()).forEach(e->System.out.print(e+" "));
	
	
	System.out.println("=====Multiply by 2===========");
	
	list.stream().map(e->e*2).forEach(System.out::println);
	
	System.out.println("====Remove duplicates====");
	
	list.stream().distinct().forEach(System.out::println);
	
	System.out.println("==Sort ascending===");
	List<Integer> sort=list.stream().sorted().collect(Collectors.toList());
	System.out.println(sort);
	
	System.out.println("===Sort descending===");
	List<Integer> sort_decending=list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
	System.out.println(sort_decending);
	
	System.out.println("===Find minimum===");
	int min=list.stream().min(Integer::compare).orElse(0);
	System.out.println(min);
	System.out.println("===Find maximum===");
	int max=list.stream().max(Integer::compare).orElse(0);
	System.out.println(max);
	
	System.out.println("===Second largest=====");
	int secounr=list.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(0);
	System.out.println(secounr);
	
	}

}

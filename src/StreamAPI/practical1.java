package StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class practical1 {
	public static void main(String[] args) {
		
		List<Integer> list1=Arrays.asList(1,2,3,4,5,6,1,2,3,4,5,6);
		System.out.println(list1);
		
		List<Integer> newlist=list1.stream().filter(i->i%2==0).collect(Collectors.toList());
		
		
		System.out.println("=========Even number==========");
		System.out.println(newlist);
		System.out.println("=========Remove dublicate============");
		List<Integer> dublicate=list1.stream().distinct().toList();
		System.out.println(dublicate);
		System.out.println("=======Maximum Number==============");
		List<Integer> maximum=list1.stream().filter(i->i>5).collect(Collectors.toList());
		System.out.println(maximum);
		System.out.println("======StartWit===================");
		List<String> startwith=Arrays.asList("Rahul","Nande","Akash","kalpana");
		List<String> start=startwith.stream().filter(a->a.startsWith("A")).collect(Collectors.toList());
		List<String> end=startwith.stream().filter(a->a.endsWith("l")).collect(Collectors.toList());
		System.out.println(start);
		System.out.println(end);
		
		System.out.println("========square number=================");
		List<Integer> number=List.of(1,2,3,6,4,5);
		List<Integer> square=number.stream().map(e->e*e).collect(Collectors.toList());
		System.out.println(square);
		System.out.println("====Sorted number one by one===============");
		number.stream().sorted().forEach(System.out::println);
		System.out.println("========compareto method");
		Integer  minimum=number.stream().min((x,y)->x.compareTo(y)).get();
		System.out.println(minimum);
		
		System.out.println("====Reverse number=============");
		List<Integer> numbers=List.of(1,2,3,6,4,5);
		numbers.stream()
			    .sorted((a,b) -> b-a)
			    .forEach(System.out::print);
		System.out.println();
		System.out.println("====count==========");
		
		long countnumber=numbers.stream().count();
		System.out.println(countnumber);
	}

}

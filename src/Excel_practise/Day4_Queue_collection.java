package Excel_practise;
import java.util.*;

public class Day4_Queue_collection {
	
	public static void main(String[] args) {
		
		Queue q=new LinkedList<>();
		
		q.offer("Rahul");
		q.offer("nande");
		q.offer(1);
		
		System.out.println(q);
		
		System.out.println(q.contains("Rahul"));
		System.out.println(q.remove("Rahul"));
		System.out.println(q);
		
		PriorityQueue p=new PriorityQueue<>();
		p.offer("Rahul");
		p.offer("nande");
		p.offer("kajal");
		p.offer("akash");
		//p.offer(1);
		
		System.out.println(p);
//		System.out.println(p.poll());
		System.out.println(p.peek());
		System.out.println(p);
		System.out.println(p.poll());
		System.out.println(p);
	}

}

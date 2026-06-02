package Practise;

class memoryallocation{
	int i;
}
public class prac3_memory_allocation {
	public static void main(String[] args) {
		
		memoryallocation m=new memoryallocation();
		m.i=100;
		
		System.out.println(m.i);
		
		// object store in heap area -> memoryallocation
		// Refrence store in Stack -> m
		
		
	}

}

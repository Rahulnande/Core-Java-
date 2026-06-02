package method;

public class prac4_method_overloading {
	
	public static void sum(int a,int b ) {
		int c=a+b;
		System.out.println(c);
		
	}
    public static void sum(int a,int b,int c) {
    	int d=a+b+c;
		System.out.println(d);
		
	}
    public static void sum(int a,int b,int c,int d) {
    	int e=a+b+c+d;
		System.out.println(e);
		
   	}
    public static void main(String[] args) {
		prac4_method_overloading.sum(10, 20);
		prac4_method_overloading.sum(10, 20,30);
		prac4_method_overloading.sum(10, 20,30,40);
	
	}

}

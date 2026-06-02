package Practise;

class method{
	
	public static void add() {
		int a=10,b=20;
		int c=a+b;
		System.out.println(c);
	}
	public static void sub() {
		int a=10,b=20;
		int c=a-b;
		System.out.println(c);
	}
	public static int mul()
	{
		int a=10,b=20;
		int c=a*b;
		
		return c;
	}
	public static void recursion(int n) {
	    if (n == 0) return;

	    System.out.println("hii rahul");
	    recursion(n - 1);
	}
	
	
}

public class prac6_Methods {
	public static void add(int a,int b)
	{
		int c=a+b;
		System.out.println(c);
	}
	public static void add(int a,int b,int c)
	{
		int d=a+b+c;
		System.out.println(d);
	}
	public static void main(String[] args) {
		
		
		method.add();
		add(10,20);
		add(10,20,30);
		int result=method.mul();
		System.out.println(result);
		method.recursion(3);
	}

	
	

}

package Assigment;

public class day3_task1_polymorphism_methodoverloading {
	public static void sum(int a,int b) {     // 
		int c=a+b;
		System.out.println(c);
		
	}
	public static void sum(int a,int b,int c) {
		int d=a+b+c;
		System.out.println(d);
		
	}
	public static void main(String[] args) {
		day3_task1_polymorphism_methodoverloading m=new day3_task1_polymorphism_methodoverloading();
		m.sum(10, 20);				//if argument is mismatch datatype error-ambigous
		m.sum(10, 20, 30);
	}

}

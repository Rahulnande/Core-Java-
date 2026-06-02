package Practise;

public class prac1_Primitive_Reference_Datatype {
	public static void main(String[] args) {
		
		//primitive datatype 
		int a=10;
		int b=a;
		b=20;
		System.out.println(a);
		System.out.println(b);
		
		//Refrence Datatype
		int []arr1= {1,2,3};
		int []arr2=arr1;
		arr2[0]=100;
		
		System.out.println(arr1[0]);
	}

}

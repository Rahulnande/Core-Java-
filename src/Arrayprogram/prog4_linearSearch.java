package Arrayprogram;

public class prog4_linearSearch {
	public static void main(String[] args) {
		int arr[]= {1,4,6,7,3,8,5};
		int n=5;
		for (int i = 0; i < arr.length; i++) {
			if(n==arr[i])
			{
				System.out.println(i);
			}
		}
	}

}

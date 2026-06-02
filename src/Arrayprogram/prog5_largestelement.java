package Arrayprogram;

public class prog5_largestelement {
	public static void main(String[] args) {
		int arr[]= {1,4,6,7,8,5};
		int large=arr[0];//1,4,6
		for (int i = 0; i < arr.length; i++) {
			if(large<arr[i])//1<1,1<4,4<6,6<7,7<8,5<8
			{
				large=arr[i];
			}
		}
		System.out.println(large);

	}

}

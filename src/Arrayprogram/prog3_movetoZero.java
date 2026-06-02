package Arrayprogram;

public class prog3_movetoZero {
	public static void main(String[] args) {
		int arr[]= {1,4,0,0,0,3};
		int j=0;
		
		for (int i = 0; i < arr.length; i++) {
			if(arr[i]!=0)//1!=0,4!=0,0!=0,
			{
				int temp=arr[i];//temp=1,4,
				arr[i]=arr[j];//arr[i]=0
				arr[j]=temp;//arr[j]=1
				j++;//1
			}
		}
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
		
		
	}

}

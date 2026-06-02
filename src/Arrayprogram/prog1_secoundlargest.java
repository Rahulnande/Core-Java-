package Arrayprogram;

public class prog1_secoundlargest {
	public static void main(String[] args) {
//		int arr[]= {1,4,6,7,3,8,5};
//		int large=Integer.MIN_VALUE;//0,1,4
//		int secound=Integer.MIN_VALUE;//0
//		
//		for (int i = 0; i < arr.length; i++) {
//			if(arr[i]>large)//1>0,4>1
//			{
//				secound=large; //0,1
//				large=arr[i]; //1,4
//			}
////			else if(arr[i]>secound && arr[i]!=large)
////			{
////				secound=arr[i];
////			}
//			else {
//                if (arr[i] > secound) {
//                	secound = arr[i];
//                }
//			
//		}
//		System.out.println(large);
//		System.out.println(secound);
		int arr[] = {1,4,6,7,3,8,8,5};

        int large = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > large) {
                second = large;
                large = arr[i];
            }
//            else
//            {
//                if (arr[i] > second) {
//                    second = arr[i];
//                }
//            }
        }

        System.out.println("Largest: " + large);
        System.out.println("Second: " + second);
	}

}

package Arrayprogram;

public class prog7_Dublicate {
	public static void main(String[] args) {
		int arr[]= {1,4,6,7,3,8,5,1,4,6,7,3,8,5};
		
		for (int i = 0; i < arr.length; i++) {
			boolean isduplicate=false;
			for (int j = 0; j <i; j++) {
				if(arr[i]==arr[j])
				{
					isduplicate=true;
					break;
				}
				
			}
			if(!isduplicate)
			{
				System.out.print(arr[i]+" ");
			}
			
		}
	}

}

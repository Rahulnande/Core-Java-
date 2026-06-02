package SimpleProgram;

public class prog6_maximumdigit {
	public static void main(String[] args) {
		int n=876931;
		int large=0;
		while(n!=0)
		{
			int d=n%10;
			if(large<d)
			{
				large=d;
			}
			n=n/10;
		}
		System.out.println(large);
		
		
	}

}

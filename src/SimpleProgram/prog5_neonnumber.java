package SimpleProgram;

public class prog5_neonnumber {
	public static void main(String[] args) {
		int n=9;
		int sum=0;
		int square=n*n;
		
		while(square!=0)
		{
			int d=square%10;
			sum+=d;
			square=square/10;
		}
		if(sum==n)
		{
			System.out.println("neon number");
		}
		else {
			System.out.println("not an neon number");
		}
	}

}

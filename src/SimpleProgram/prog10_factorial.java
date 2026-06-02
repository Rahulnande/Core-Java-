package SimpleProgram;

public class prog10_factorial {
	public static void main(String[] args) {
		int n=5;
		for (int i = 1; i <=n; i++) {
			if(n%i==0)
			{
				System.out.println("factorial"+i);
			}
		}
	}

}

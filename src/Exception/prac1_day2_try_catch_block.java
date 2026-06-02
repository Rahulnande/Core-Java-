package Exception;

public class prac1_day2_try_catch_block {
	public static void main(String[] args) {
		try {
			int n=10/0;
			System.out.println(n);
			
		}
		catch(Exception e)
		{
			System.out.println("number is not divisble by 0");
		}

	}
	
}

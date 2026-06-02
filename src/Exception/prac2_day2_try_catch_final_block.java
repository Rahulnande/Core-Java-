package Exception;

public class prac2_day2_try_catch_final_block {
	public static void main(String[] args) {
		try {
			int n=10/0;
			System.out.println(n);
			
		}
		catch(Exception e)
		{
			System.out.println("number is not divisble by 0");
		}
		finally{
			System.out.println("welcome to Exception");
		}

	}

}

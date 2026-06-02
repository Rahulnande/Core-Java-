package SimpleProgram;

public class prog7_leapyear {
	public static void main(String[] args) {
		int n=1600;
		if(n%4==0 &&n%100!=0||n%400==0)
		{
			System.out.println("Leapyyear");
		}
		else {
			System.out.println("not an leap year");
		}
	}

}

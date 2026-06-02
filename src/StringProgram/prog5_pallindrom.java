package StringProgram;

public class prog5_pallindrom {
	public static void main(String[] args) {
		String s="madam";
		String rev="";
		for (int i = s.length()-1; i >=0; i--) {
			rev=rev+s.charAt(i);
		}
		if(rev.equalsIgnoreCase(s))
		{
			System.out.println("pallindrom");
		}
		else {
			System.out.println("not an pallindrom");
		}
	}

}

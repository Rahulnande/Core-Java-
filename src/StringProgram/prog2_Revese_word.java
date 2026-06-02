package StringProgram;

public class prog2_Revese_word {
	public static void main(String[] args) {
		String s="java is best java is best";
		String m[]=s.toLowerCase().split(" ");
		String rev=" ";
		for (int i = m.length-1; i >=0; i--) {
			
			System.out.print(m[i]+" ");
		}
	}

}

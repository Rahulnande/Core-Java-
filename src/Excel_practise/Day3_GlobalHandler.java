package Excel_practise;

class GlobalHandler {
	
	public static void handle(Exception e) {
		System.out.println("Error :"+ e.getMessage());
	}
}
public class Day3_GlobalHandler {
	public static void main(String[] args) {
		int a=1,b=0;
		try {
		int c=a/b;
		System.out.println(c);
		}
		catch (Exception e) {
			 GlobalHandler.handle(e);
		}
	}

}

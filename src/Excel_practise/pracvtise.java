package Excel_practise;

class a{
	public void add() {
		System.out.println("add");
	}
}
class b extends  a{
public void add() {
		
	super.add();
		int a=10,b=20;
		int c=a+b;
		System.out.println(c);
	}
	
}
public class pracvtise {
	public static void main(String[] args) {
		a b= new b();
		b.add();
		
		
	
	}
	

}

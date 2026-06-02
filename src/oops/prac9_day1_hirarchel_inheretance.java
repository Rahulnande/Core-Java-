package oops;


class parentss{
	String surname="nande";
	public void surnames() {
		System.out.println("Family surname is nande");
	}
	
}
class son extends parentss{
	String name="rahul";
	
	
}
class daughter extends parentss{
	String name="sneha";
}
public class prac9_day1_hirarchel_inheretance {
	public static void main(String[] args) {
		son s=new son();
		System.out.println(s.name+" "+s.surname);
		s.surnames();
		daughter d=new daughter();
		System.out.println(d.name+" "+d.surname);
		d.surnames();
		
	}

}

package oops;

class parents{
	String name="Jamuni";
	String surname="nande";
	
}
class child extends parents{
	String childname="rahul";
}
public class prac6_day1_Single_inheretance {
	public static void main(String[] args) {
		child c=new child();
		System.out.println(c.childname+" "+c.name+" "+c.surname);
		
		
	}

}

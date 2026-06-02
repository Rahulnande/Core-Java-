package markerInterface;

interface network{
	
}
class Rahul implements network{
	String message;
	
	Rahul(String message)
	{
		this.message=message;
	}
}
class Kajal{
	
	String message;
	public Kajal(String message) {
		this.message=message;
	}

	
}
public class MarkerInterface_practical {
	
	public static void permission(Object obj) {
		if(obj instanceof network)
		{
			
			System.out.println("Permission approve to send message via internet");
		}
		else {
			System.out.println("Permission not approve to send message via internet");
		}
		
	}
	
	
	public static void main(String[] args) {
		Rahul r=new Rahul("Rahul Sending msg through internet");
		Kajal k=new Kajal("Kajal Sending msg through internet");
		
		permission(r); // Passing Rahul
        permission(k); // Passing Kajal
		
	}

}

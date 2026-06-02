package practical;

public class employee {
	private String name="Rahul";
	String surname="nande";
	
	 public employee() {
	        System.out.println("Default Constructor");
	    }

	    private employee(String name) {
	        System.out.println("Private Constructor: " + name);
	    }
	private void Display() {
		System.out.println("welcome");
	}
	public void run() {
		System.out.println("bye bye");
	}

}

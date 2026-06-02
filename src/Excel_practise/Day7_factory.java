package Excel_practise;

interface operation{
	public void execute(int a,int b);
}

class add implements operation{
	@Override
	public void execute(int a, int b) {
		System.out.println("addition of a+b is :"+(a+b));
		
	}
}
class sub implements operation{
	@Override
	public void execute(int a, int b) {
		System.out.println("subtraction is a-b is :"+(a-b));
		
	}
}
class operationfactory {
	
	public static operation getOperation(String type) {
		if (type.equals("ADD")) {
			return new add();
		}
		 else if (type.equals("SUB")) {
	            return new sub();
	        }
		return null;
		
	}
}

public class Day7_factory {
	public static void main(String[] args) {
		operation o=operationfactory.getOperation("SUB");
		o.execute(1, 2);
	}

}



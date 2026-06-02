package oops;
interface song{
	void favsong();
}
interface singer{
	void author();
}
 class youtube implements song,singer{

	public void favsong() {
		System.out.println("heeriyee");
	}
	public void author() {
		System.out.println("atif aslam");
	}
	
}
public class prac8_day1_multiple_inheretance {
	public static void main(String[] args) {
		youtube y=new youtube();
		y.favsong();
		y.author();
		
		System.out.println("===========");
		singer s=new youtube();
		s.author();
		
		System.out.println("===========");
		song s1=new youtube();
		s1.favsong();
		
		
			
			
	}

}

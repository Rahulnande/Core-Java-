package oops;

interface youtubes{
	void channel();

	
}
interface singers{
	void author();
}
class songs implements youtubes,singers{
	public void channel() {
		System.out.println("yo yo");
	}
	public void author() {
		System.out.println("honey singh");
	}
}

public class prac13_day2_interface {
	public static void main(String[] args) {
		
		youtubes y=new songs();
		y.channel();
		System.out.println("================");
		singers s=new songs();
		s.author();
	}

}

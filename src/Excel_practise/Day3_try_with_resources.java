package Excel_practise;

import java.io.BufferedReader;
import java.io.FileReader;

public class Day3_try_with_resources {
	public static void main(String[] args) {
		try(BufferedReader read=new BufferedReader(new FileReader("Employee.txt"))){
			
			String line=read.readLine();
			System.out.println(line);
		}
		catch (Exception e) {
			// TODO: handle exception
			System.out.println("Invalide path or resources");
		}
	}

}

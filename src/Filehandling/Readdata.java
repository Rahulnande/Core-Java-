package Filehandling;

import java.io.FileReader;

public class Readdata {
	public static void main(String[] args) {
		try {
			FileReader r=new FileReader("newfile.txt");
			
			int i;
			
			while((i=r.read())!=-1)
			{
				System.out.print((char)i);
			}
			r.close();
	
		} catch (Exception e) {
			System.out.println("file not found");
		}
	}

}

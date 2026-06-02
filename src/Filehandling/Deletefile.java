package Filehandling;

import java.io.File;

public class Deletefile {
	public static void main(String[] args) {
		
		
		try {
			File f=new File("newfile.txt");
			if(f.delete())
			{
				System.out.println("File deleted :"+ f.getName());
				
			}
			else {
				System.out.println("file not found");
			}
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
	}

}

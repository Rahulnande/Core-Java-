package Filehandling;

import java.io.File;
import java.io.IOException;

public class CreateFile {
	public static void main(String[] args) throws Exception {
		File f=new File("newfile.txt");
		
		if(f.createNewFile())
		{
			System.out.println("File is Created..");
		}
		else 
		{
			System.out.println("File is not created..");
		}
	}

}

package Filehandling;

import java.io.FileWriter;

public class WriteData {
	public static void main(String[] args) {
		
	
		try {
			FileWriter obj=new FileWriter("newfile.txt");
			obj.write("Write anything in new file...");
			obj.close();
			System.out.println("Writing in file succesfully");
		}catch (Exception e) {
			System.out.println("File not found");
		}
		
	}

}

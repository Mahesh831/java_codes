package com.java.files;

import java.io.*;

public class AddData {

	public static void main(String[] args) {
		
		try {
			FileWriter myFile = new FileWriter("C:\\FileDemo.txt");
		
			myFile.write("Java Files Concept");
			System.out.println("Data Added");
			myFile.close();//close cheyali
		}
		catch(IOException e) {
			e.printStackTrace();
		}
		

	}

}

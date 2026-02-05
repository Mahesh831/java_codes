package com.java.files;

import java.io.*;

public class CreateFile {

	public static void main(String[] args) {
		
		
		try {
			File myFile = new File("C:\\FileDemo.txt");
			if(myFile.createNewFile()) {
				System.out.println("File Created");
			}
			else {
				System.out.println("Failed to create File");
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		

	}

}

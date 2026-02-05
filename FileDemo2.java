package com.java.files;

import java.io.*;

public class FileDemo2 {

	public static void main(String[] args) {
		
		
		try {
			File myFile = new File("C:\\FileDemo.txt");
			if(myFile.exists()) {
				System.out.println("File Existing");
				System.out.println(myFile.getName());
				System.out.println(myFile.getAbsolutePath());
				System.out.println(myFile.length());
				System.out.println(myFile.canRead());
				System.out.println(myFile.canWrite());
			}
			else {
				System.out.println("File Not Found");
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		

	}

}

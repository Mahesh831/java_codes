package com.java.files;

import java.io.*;
import java.util.Scanner;

public class ReadData {

	public static void main(String[] args) {
		
		try {
			File myFile = new File("C:\\FileDemo.txt");
			Scanner sc = new Scanner(myFile);
			
			while(sc.hasNextLine()) {
				String data = sc.nextLine();
				System.out.println(data);
			}
			sc.close();//close cheyali
		}
		catch(IOException e) {
			e.printStackTrace();
		}
		

	}

}

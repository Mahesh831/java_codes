package com.java.files;

import java.io.FileOutputStream;


public class OutputStreamDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			FileOutputStream os = new FileOutputStream("C:\\FileDemo.txt");
			
			String s = "New Data";//FOS will accept string data
			byte b[] = s.getBytes();//so converting into bytes
			os.write(b);
			System.out.println("Inserted");
			
			os.close();
		}
		catch(Exception e){
			System.out.println(e);
		}

	}

}

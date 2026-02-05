package com.java.files;

import java.io.FileInputStream;


public class InputStreamDemo {

	public static void main(String[] args) {

		try {
			FileInputStream fis = new FileInputStream("C:\\FileDemo.txt");
			int i=0;
			while((i=fis.read())!=-1) {
				System.out.println((char)i);//int output in chars , otherwise it gives one number of the 1st char.
			}
			fis.close();
		}
		catch(Exception e){
			System.out.println(e);
		}

	}

}

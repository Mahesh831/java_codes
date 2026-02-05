package com.java.SerializationAndDeserialization;
import java.io.*;

class Employee implements Serializable{
	int num;
	String name;
	
	Employee(int num, String name){
		this.num=num;
		this.name=name;
	}
}

public class DeserializationDemo {

	public static void main(String[] args) {
		
		try {
			
			FileInputStream fis = new FileInputStream("C:\\serz.txt");
			ObjectInputStream ois = new ObjectInputStream(fis);
			Employee e = (Employee) ois.readObject();//converts byte stream into obj 
			
			ois.close();
			fis.close();
			
			System.out.println("Emp Number: "+e.num+", Name: "+e.name);
		}
		catch(Exception e) {
			e.printStackTrace();
		}

	}

}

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

public class SerializationDemo {

	public static void main(String[] args) {
		
		try {
			Employee e = new Employee(111,"Roman");
			
			FileOutputStream fos = new FileOutputStream("C:\\serz.txt");
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(e);//converts obj into byte stream
			
			oos.close();
			fos.close();
			
			System.out.println("Emp Number: "+e.num+", Name: "+e.name);
		}
		catch(Exception e) {
			e.printStackTrace();
		}

	}

}

package com.java.constructors;

public class Default {
	int a;
	public static void main(String[] args) {
		Default d = new Default();//here Default() is a constructor
		System.out.println(d.a); 
		

	}
//here we dont give any constructor, then jvm will createa zero param cons and
//gives default values as 0 for int , space for char and 0.0 for double. 
}

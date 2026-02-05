package com.java.methodoverloading;

public class ConstructorDemo {
	ConstructorDemo(){
		System.out.println("first ");
	}
	
	ConstructorDemo(String name){
		System.out.println("second one " +name);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConstructorDemo cd = new ConstructorDemo("Mahesh");
		
	}

}

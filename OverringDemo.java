package com.java.methodoverriding;

class Demo{//here return type should be same 
	void msg() {
		System.out.println("Parent method");
	}
}

public class OverringDemo extends Demo{

	void msg() {//here return type should be same 
		System.out.println("Child method");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//OverringDemo ov = new OverringDemo();// here based on  object of class we create it will execute
		//Demo d = new Demo();
		Demo od = new OverringDemo();//execute child class method
		//ov.msg();
		od.msg();
	}

}

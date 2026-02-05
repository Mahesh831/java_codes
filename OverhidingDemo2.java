package com.java.methodoverriding;

class Demo1{//here return type should be same 
	static void msg() {
		System.out.println("Parent method");
	}
}

public class OverhidingDemo2 extends Demo1{

	static void msg() {//here return type should be same 
		System.out.println("Child method");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		OverhidingDemo2 o2 = new OverhidingDemo2();//executes the method of the object reference
		o2.msg();
		
	}

}

package com.java.superkeyword;

class Parent2{
	Parent2(){
		System.out.println("Parent class Cons");
	}
}
public class SuperCons extends Parent2{
		SuperCons() 
		{
		super();
		System.out.println("Child class Cons");
	}
		
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SuperCons sp = new SuperCons();

	}

}

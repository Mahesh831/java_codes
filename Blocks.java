package com.java.instanceandstaticblocks;

public class Blocks {
	
	static {
		System.out.println("static block executes 1st");
	}
	
	Blocks(){
	System.out.println("zero cons");
	}
	
	Blocks(int x){
	System.out.println("param cons");
	}
	
	{
		System.out.println("instance block executes the no of times object creates");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main secound");
		Blocks b = new Blocks();
		Blocks b2 = new Blocks(2);

	}

}

package com.java.conditionalstmts;

public class IfelseDemo {

	public static void main(String[] args) {
		int x= 5;
		int y=10;
		
		if(x>y) {
			System.out.println("x greater than y");
		}
		else {
			System.out.println("y i greater than x");
		}
		
		System.out.println(x>y?"x>y":"y>x");//ternary operator

	}

}

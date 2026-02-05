package com.java.conditionalstmts;

public class ElseifDemo {

	public static void main(String[] args) {
		
		int marks = 88;
		
		if(marks>85) {
			System.out.println("A Grade");
		}
		else if(marks>75) {
			System.out.println("B Grade");
		}
		else if(marks>55) {
			System.out.println("C Grade");
		}
		else if(marks>35) {
			System.out.println("D Grade");
		}
		else {
			System.out.println("Fail");
		}

	}

}

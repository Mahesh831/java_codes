package com.java.methods;

public class Factorial {
//factorial program using RECURSION
	int fact(int n) {
		
		if(n==1) {
			return 1;
		}
		
		int x = n*fact(n-1); //heree we are calling  method itself is called as recursion.
		return x;
	}
	
	public static void main(String[] args) {
		Factorial f = new Factorial();
		int result = f.fact(5);
		System.out.println(result);

	}

}

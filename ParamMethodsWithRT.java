package com.java.methods;

public class ParamMethodsWithRT {

	int add(int x, int y) { 
		int z=x+y;
		return z;
	}
	
	public static void main(String[] args) {
		
		ParamMethodsWithRT pm = new ParamMethodsWithRT();
		
		int result = pm.add(12, 16);
		System.out.println(result);

	}

}

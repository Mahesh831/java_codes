package com.java.methods;

public class ParamMethodsWRT {//without returntype

	void add(int x, int y) { 
		int z=x+y;
		System.out.println(z);
	}
	
	public static void main(String[] args) {
		
		ParamMethodsWRT pm = new ParamMethodsWRT();
		
		pm.add(12, 18);

	}

}

package com.java.methods;

public class ArrayParamMethods2 {
	int sum;
	
	int total(int[] temp) {
		for(int nos:temp) {
			sum = sum+nos;
		}
		return sum;
	}

	public static void main(String[] args) {
		
		int[] arr = {11,22,33,44,55};
		
		ArrayParamMethods2 ap = new ArrayParamMethods2();
		int result = ap.total(arr);
		System.out.println(result);

	}

}

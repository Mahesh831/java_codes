package com.java.methods;

public class ArrayParamMethods {
	
	void showValues(int[] temp) {
		for(int nos:temp) {
			System.out.println(nos);
		}
	}

	public static void main(String[] args) {
		int[] arr = {11,22,33,44,55};
		
		ArrayParamMethods ap = new ArrayParamMethods();
		ap.showValues(arr);

	}

}

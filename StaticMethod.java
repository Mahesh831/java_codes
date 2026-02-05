package com.java.methodoverloading;

public class StaticMethod {
	
	static void dis(int x, int y) {
		System.out.println("1st Static Method");
	}
	
	static void dis(int x, double y) {
		System.out.println("2nd  Static Method");
	}

	public static void main(String[] args) {//only this method will be eecuted
		// TODO Auto-generated method stub
		dis(8,9);
		dis(6,7.0);
	}

}

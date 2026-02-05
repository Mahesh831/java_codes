package com.java.methodoverloading;

public class MainMethod {
	
	public static void main(int[] args) {
		System.out.println("int array method");
	}
	
	public static void main(int args) {
		System.out.println("int args method");
	}

	public static void main(String[] args) {//only this method will be eecuted
		// TODO Auto-generated method stub
		main(new int[] {2,3,4,5});
		main(6);
	}

}

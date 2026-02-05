package com.java.Abstarctthings;

interface C1 {
	int v=5;//by default "public static final"
	public abstract void m1();//here every method in interface will be "public abstract"
}

interface C2 {
	int v2=15;//by default "public static final"
	public abstract void m2();//here every method in interface will be "public abstract"
	default void md() {
		System.out.println("default method in java 8 to avoid override");
	}
	static void ms() {
		System.out.println("static method introduced in java 9 ");
	}
}

interface C3 extends C1, C2 {
	int v3=55;//by default "public static final"
	public abstract void m3();//here every method in interface will be "public abstract"
}

class InterfaceDemo implements C3{
	
	public void m1() {//here have to add public 
		System.out.println("Overriding first abstract method");
	}
	
	public void m2() {//here have to add public 
		System.out.println("Overriding Secound abstract method");
	}
	
	public void m3() {//here have to add public 
		System.out.println("Overriding Third abstract method");
	}
	public static void main(String[] args) {
		C3 id = new InterfaceDemo();
		System.out.println(v);
		id.m1();
		
		C3 id2 = new InterfaceDemo();
		System.out.println(v2);
		id2.m2();
		
		C3 id3 = new InterfaceDemo();
		System.out.println(v3);
		id3.m3();
		id3.md();
		
		C2.ms();
		
	}
}
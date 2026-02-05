package com.java.constructors;

public class ParamCons {//parameterized multiple constructors
	
	String name;
	int rollno;
	String branch;

	public static void main(String[] args) {
		
		ParamCons p = new ParamCons("Mahesh");
		ParamCons p1 = new ParamCons(513,"CSE");
		ParamCons p2 = new ParamCons("Mahesh",513,"CSE");

	}
	
	ParamCons(String n){
		name = n;
		System.out.println("1st Cons");
		System.out.println("Name -> "+n);
	}
	
	ParamCons(int r, String b){
		rollno = r;
		branch = b;
		System.out.println("2nd Cons");
		System.out.println("Roll Num -> "+r+", Branch -> "+b);
	}
	
	ParamCons(String n, int r, String b){
		name = n;
		rollno = r;
		branch = b;
		System.out.println("3rd Cons");
		System.out.println("Name -> "+n+", Roll Num -> "+r+", Branch -> "+b);
	}

}

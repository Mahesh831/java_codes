package com.java.enums;

enum Level{
	LOW,
	MEDIUM,
	HIGH //these are constants, by default they will be "public static final"
}


public class EnumDemo {

	public static void main(String[] args) {

		Level en = Level.MEDIUM;//accessing medium constants
		System.out.println(en);
		
		for(Level x:Level.values()) { //accessing all enum values
			System.out.println(x);
		}
	}

}

package com.java.concepts;

public class StringBufferDemo {

	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("Hello Bro");
		
		System.out.println(sb);
		
		System.out.println(sb.length());
		
		System.out.println(sb.append(" Ela unavu"));
		
		System.out.println(sb.substring(1));
		
		System.out.println(sb.substring(1,4));
		
		System.out.println(sb.insert(6,", hi, "));
		
		System.out.println(sb.replace(6,12,"dear "));
		
		System.out.println(sb.deleteCharAt(12));
		
		System.out.println(sb.delete(12,17));
		
		System.out.println(sb.reverse());
		

	}

}

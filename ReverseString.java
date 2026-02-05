package com.java.concepts;

public class ReverseString {
	

//	String n = "Mahesh";
//	String rev;
//	
//	for(int i=0; i<=n.size();i--) {
//		System.out.println(i);
//	}
	public static void main(String args[]) {
	StringBuffer n = new StringBuffer("Mahesh");
	StringBuffer r = n.reverse();
	
	System.out.println(r);
	}	
}

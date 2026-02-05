package com.java.concepts;

public class MultiDArraysDemo {

	public static void main(String[] args) {
		
//		int arrName[][] = new int[2][2];
//		
//		arrName[0][0]=1;
//		arrName[0][1]=2;
//		arrName[1][0]=3;
//		arrName[1][1]=4;
		
		//or
		
		int arrName[][] = {{1,2,3},{4,5,6},{7,8,9}};
		
		//use two forEach statements to print 
		
		for(int []x:arrName) {
			for(int y:x) {
				System.out.print(y+" "); //here print is used to print output in same line
			}
			System.out.println();
		}

	}

}

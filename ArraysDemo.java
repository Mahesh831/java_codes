package com.java.concepts;

public class ArraysDemo {

	public static void main(String[] args) {
		
		int arr[] = {5,7,9,11,13};
		//or
		
//		int arr[] = new int[5];
//		
//		arr[0]=5;
//		arr[1]=7;
//		arr[2]=9;
//		arr[3]=11;
//		arr[4]=13;
		
//		for(int i=0;i<arr.length;i++) {
//			System.out.println(arr[i]);
//		}
		
		//or
		//forEach is mostly used
		for(int x:arr) {
			System.out.println(x);
		}
	
	}

}

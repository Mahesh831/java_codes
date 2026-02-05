package com.java.concepts;

public class BreakDemo {

	public static void main(String[] args) {
		int sum = 0, capacity=10;
		
		for(int i=1;i<=10;i++) {
			System.out.println(i);
			
			sum = sum+i;
			
			if(sum>=capacity) {//stops execution when this condition becomes true
				break;
			}
		}
		System.out.println(sum);

	}

}

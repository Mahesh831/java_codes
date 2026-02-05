package com.java.concepts;

public class ContinueDemo {

	public static void main(String[] args) {

			for(int i=1;i<=10;i++) {

			if(i==3 |i==5 |i==8)//skips only these no's
				continue;

			System.out.println(i);
			}

	}

}

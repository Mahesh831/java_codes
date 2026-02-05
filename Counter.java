package com.java.instancxe_variable_vs_static_variable;

public class Counter {
	
		int count=0;//instance Variable
		
		Counter(){
			count++;
			System.out.println(count);
		}

	public static void main(String[] args) {
		Counter c = new Counter();//0+1=1
		Counter c1 = new Counter();//0+1=1
		Counter c2 = new Counter();//0+1=1

	}

}

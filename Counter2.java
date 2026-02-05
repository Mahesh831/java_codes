package com.java.instancxe_variable_vs_static_variable;

public class Counter2 {
	
		static int count=0;//instance Variable
		
		Counter2(){
			count++;
			System.out.println(count);
		}

	public static void main(String[] args) {
		Counter2 c = new Counter2();//1+1=2
		Counter2 c1 = new Counter2();//2+1=3
		Counter2 c2 = new Counter2();//3+1=4s

	}

}

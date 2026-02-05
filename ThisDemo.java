package com.java.constructors;

public class ThisDemo {
	
	int x;
	
	ThisDemo(int x){
		this.x=x;
	}
	
	void display() {
		System.out.println(x);
	}
	
	public static void main(String[] args) {
		ThisDemo t = new ThisDemo(15);
		t.display();
	}

}

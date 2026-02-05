package com.java.superkeyword;

class Parent{
	int x=30;//instance variable
}
public class SuperVariable extends Parent{
	int x=20;//instance var
	void msg() {
		int x=10;//local variable
		System.out.println(x);
		System.out.println(this.x);//prints iv
		System.out.println(super.x);//prints parent iv
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SuperVariable sp = new SuperVariable();
		sp.msg();

	}

}

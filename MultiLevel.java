package com.java.inheritance;

class Add{
	int a=6;
	int b=3;
	void add() {
	System.out.println(a+b);
	}
}

class Sub extends Add{
	void sub() {
	System.out.println(a-b);
	}
}

class Mul extends Sub{
	void mul() {
	System.out.println(a*b);
	}
}

class Div extends Mul{
	void div() {
	System.out.println(a/b);
	}
}

public class MultiLevel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Div d = new Div();//have to create object of child class for accessing
		d.add();
		d.sub();
		d.mul();
		d.div();

	}

}

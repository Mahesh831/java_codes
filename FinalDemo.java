package com.java.finalkeyword;

//final class FinalDemo1{ //final class
class FinalDemo1{
//	final void display() {
	void display() {
//		final int y =10;
		int y = 10;
		y = y+10;
		System.out.println(y); 
		
	}
}

public class FinalDemo extends FinalDemo1 {
	void display() {
		System.out.println("20");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FinalDemo fd = new FinalDemo();
		fd.display();

	}

}

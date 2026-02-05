package com.java.multithreading;

//using thread class
public class DemoThreads extends Thread {
	
	public void run() {
		System.out.println("Overriding the run() of Thread class");
	}

	public static void main(String[] args) {
		
		DemoThreads dt = new DemoThreads();
		Thread t = new Thread(dt);//attached user-defined thread class to thread class
		
		t.start();//calling start method for executing run()
		
	}

}

package com.java.multithreading;

//using Runnable interface achieve multithreading
public class DemoThreads2 implements Runnable {
	
	public void run() {
		System.out.println("Overriding the run() of Runnable Interface");
		
		//currentThread method is used, to know which thread is executed
		Thread ct = Thread.currentThread();
		System.out.println(ct);
	}

	public static void main(String[] args) {
		
		DemoThreads2 dt = new DemoThreads2();
		Thread rt = new Thread(dt);//attached user-defined thread class to thread class
		
		rt.start();//calling start method for executing run()
		
		//main thread
		Thread ct = Thread.currentThread(); 
		System.out.println(ct);
		
	}

}

package com.java.multithreading;

public class DaemonThreadDemo implements Runnable {
	
	public void run() {
		System.out.println("Daemon Threads");
	}

	public static void main(String[] args) {
		
		DaemonThreadDemo dt = new DaemonThreadDemo();
		
		Thread t = new Thread(dt);
		
		t.setDaemon(true);//should be given above start()
		t.start();

	}

}

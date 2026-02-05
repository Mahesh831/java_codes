package com.java.multithreading;

public class DataInconsistancyExmple implements Runnable{
	
	int count;
//example of "Data Inconsistancy" this occurs when two threads t,t2 access mt object at same time.
	//to override this "Thread Synchronization" is used.
	
	public synchronized void run() {//synchronized is added so problem solved
		for(int i=1;i<=10000;i++) {
			
			count++;
		}
	}
	
	public static void main(String[] args) {
		
		//threads will execute randomly  not in order
		
		DataInconsistancyExmple mt = new DataInconsistancyExmple();
		
		Thread t = new Thread(mt);
		Thread t2 = new Thread(mt);
		
		t.start();
		t2.start();
		
		t.setName("First Thread");
		t.setPriority(1);//or
		t2.setPriority(Thread.MAX_PRIORITY);
		
		System.out.println(t.getName());
		System.out.println(t.getPriority());
		System.out.println(t2.getPriority());
		System.out.println(t.isAlive());//method to check thread state live or dead
		
		try {
			t.join();//used to execute this thread first
			t2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println(mt.count);
		System.out.println(t.isAlive());//method to check thread state live or dead<,, after execution thread goes dead
	}

}

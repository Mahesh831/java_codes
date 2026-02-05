package com.java.multithreading;

public class DemoMultiThreads implements Runnable{
	
	String name;
	
	DemoMultiThreads(String name1){
		name = name1;
	}
	
	public void run() {
		for(int i=1;i<=10;i++) {
			
			try {
				Thread.sleep(1000);//accepts time in milli secounds , used to hold the threads execution for given time.
			}
			catch(InterruptedException e) {
				System.out.println(e);
			}
			System.out.println(name +": "+i);
		}
	}
	
	public static void main(String[] args) {
		
		//threads will execute randomly  not in order
		
		DemoMultiThreads mt = new DemoMultiThreads("Thread1");
		DemoMultiThreads mt2 = new DemoMultiThreads("Thread2");
		
		Thread t = new Thread(mt);
		Thread t2 = new Thread(mt2);
		
		t.start();
		try {
			t.join();//used to execute this thread first
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		t2.start();
		
		for(int i=1;i<=10;i++) {
			System.out.println("main thread "+i);
		}
		
	}

}

package com.java.multithreading;

class Banking{
	int amount=10000;
	
	//all method should be synchronized for using InternThread
	public synchronized void withdraw(int amt) {
		System.out.println("Withdraw");
		if(amt>amount) {
			System.out.println("Withdraw Transaction failed due to low balance");
			try {
				wait();//method to keep thread in waiting state
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		amount = amount-amt;
		System.out.println("Withdraw Transaction Successful & Available balance is: "+amount);
	}
	
	public synchronized void deposit(int amt) {
		System.out.println("Deposit");
		amount = amount+amt;
		System.out.println("Deposit Transaction Successful & Available balance is: "+amount);
		notify();//calls the thread which is in waiting state
	}
}


public class InterThreadDemo {

	public static void main(String[] args) {
		
		Banking b = new Banking();
		
		//new way of thread creation
		new Thread() {
			public void run() {
				b.withdraw(15000);
			}
		}.start();
		
		new Thread() {
			public void run() {
				b.deposit(20000);
			}
		}.start();

	}

}

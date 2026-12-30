package com.java.multithreading;

class MyThreadO extends Thread {

	@Override
	public void run() {
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
}
public class ThreadLifecycleDemo1 {
	public static void main(String[] args) {
		
//		Thread in -> New State
		MyThreadO t1 = new MyThreadO();
		
//		System.out.println(t1.getState()); //O/p -> NEW
		
		t1.start();
		
		System.out.println(t1.getState()); // O/p -> RUNNABLE
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
//		System.out.println(t1.getState()); // O/p -> TIMED_WAITING
		
		
	}

}

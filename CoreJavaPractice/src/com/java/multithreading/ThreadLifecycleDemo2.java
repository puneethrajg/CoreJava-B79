package com.java.multithreading;


class MyThreadL extends Thread {
	
	@Override
	public void run() {
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
public class ThreadLifecycleDemo2 {
	public static void main(String[] args) throws InterruptedException{
		
		MyThreadL t1 = new MyThreadL();
		t1.start();
		
		t1.join();
		
//		System.out.println(t1.getState()); // O/p -> TERMINATED
		
	}

}

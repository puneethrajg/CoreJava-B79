package com.java.multithreading;

class MyThread extends Thread{
	
	public void run(){
		
		for(int i = 0; i <= 10; i++) {
			
			System.out.println(i);
			try {
				Thread.sleep(2000);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		
	}
}
public class MultithreadingDemo1 {
	public static void main(String[] args) {
		
		MyThread t1 = new MyThread();
		
		t1.start();

	}
	
}

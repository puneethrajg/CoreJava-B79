package com.java.multithreading;

class MyThread1 extends Thread {

	public void run() {
		evenNumber();
	}

	public void evenNumber() {

		for (int i = 2; i <= 20; i += 2) {

			System.out.println(i);
		}
	}

}

class MyThread2 extends Thread {

	public void oddNumber() {
		for (int i = 1; i <= 20; i++) {

			if (i % 2 != 0) {
				System.out.println(i);
			}
		}
	}

	public void run() {
		
		oddNumber();
	}
}

public class MultithreadingDemo2 {

	public static void main(String[] args) {

		MyThread1 t1 = new MyThread1();
		MyThread2 t2 = new MyThread2();
		
		t1.start();
		t2.start();
		
	}
}

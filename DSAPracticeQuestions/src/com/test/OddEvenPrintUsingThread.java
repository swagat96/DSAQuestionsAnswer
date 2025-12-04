package com.test;

public class OddEvenPrintUsingThread {

	private int number = 1;
	private final int max = 10; // upper limit
	private final Object lock = new Object();

	public static void main(String[] args) {
		OddEvenPrintUsingThread printer = new OddEvenPrintUsingThread();

		Thread oddThread = new Thread(printer::printOdd, "OddThread");
		Thread evenThread = new Thread(printer::printEven, "EvenThread");

		oddThread.start();
		evenThread.start();
	}

	private void printOdd() {
		synchronized (lock) {
			while (number <= max) {
				if (number % 2 == 1) {
					System.out.println(Thread.currentThread().getName() + " : " + number++);
					lock.notify(); // wake up even thread
				} else {
					try {
						lock.wait();
					} // wait until it's odd's turn
					catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
			}
		}
	}

	private void printEven() {
		synchronized (lock) {
			while (number <= max) {
				if (number % 2 == 0) {
					System.out.println(Thread.currentThread().getName() + " : " + number++);
					lock.notify(); // wake up odd thread
				} else {
					try {
						lock.wait();
					} // wait until it's even's turn
					catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
			}
		}
	}

}

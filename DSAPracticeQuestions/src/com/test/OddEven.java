package com.test;

public class OddEven {
	private int number = 1;
	private final int max = 10; // upper limit
	private final Object ob = new Object();

	void printEven() {
		synchronized (ob) {
			for (;number <= max; number++) {
				if (number % 2 == 0) {
					System.out.println(number);
					ob.notifyAll();
				} else {
					try {
						ob.wait();
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
			}
		}

	}

	void printOdd() {
		synchronized (ob) {
			for (;number <= max; number++) {
				if (number % 2 == 1) {
					System.out.println(number);
					ob.notifyAll();
				} else {
					try {
						ob.wait();
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
			}
		}

	}

	public static void main(String[] args) {

		OddEven oddEvenThread = new OddEven();

		Thread t3 = new Thread(() -> oddEvenThread.printEven());
		Thread t4 = new Thread(() -> oddEvenThread.printOdd());

		t3.start();
		t4.start();
	}

}

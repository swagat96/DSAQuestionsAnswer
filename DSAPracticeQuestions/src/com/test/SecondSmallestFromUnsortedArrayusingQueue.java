package com.test;

import java.util.PriorityQueue;

public class SecondSmallestFromUnsortedArrayusingQueue {

	public static void main(String[] args) {
		int[] arr = { 2, 5, 6, 8, 3, 10 };
		PriorityQueue<Integer> queue = new PriorityQueue<Integer>();
		for (int num : arr) {
			queue.offer(num);
		}

		int index = 2;
		int count = 1;

		for (int num : queue) {
			if (index == count) {
				System.out.println(num);
				break;
			}
			count++;
		}
	}

}

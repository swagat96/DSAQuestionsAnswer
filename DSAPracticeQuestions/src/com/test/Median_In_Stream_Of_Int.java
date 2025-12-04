package com.test;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class Median_In_Stream_Of_Int {

	public static void printMedian(int arr[]) {

		// Max-heap for the lower half
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        // Min-heap for the upper half
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];

            // Add to maxHeap first
            if (maxHeap.isEmpty() || num <= maxHeap.peek()) {
                maxHeap.offer(num);
            } else {
                minHeap.offer(num);
            }

            // Balance heaps so that difference in size is at most 1
            if (maxHeap.size() > minHeap.size() + 1) {
                minHeap.offer(maxHeap.poll());
            } else if (minHeap.size() > maxHeap.size()) {
                maxHeap.offer(minHeap.poll());
            }

            // Calculate median
            double median;
            if (maxHeap.size() == minHeap.size()) {
                median = (maxHeap.peek() + minHeap.peek()) / 2.0;
            } else {
                median = maxHeap.peek();
            }

            System.out.println("Median after reading " + (i + 1) + " element(s): " + median);
        }
    }

	public static void main(String[] args) {
		int arr[] = { 5, 15, 1, 3 };
		printMedian(arr);
	}

}
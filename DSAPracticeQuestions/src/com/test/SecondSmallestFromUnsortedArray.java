package com.test;

public class SecondSmallestFromUnsortedArray {

	public static void main(String[] args) {
		int[] arr = { 2, 5, 6, 8, 3, 10 };
		int smallest = Integer.MAX_VALUE;
		int secondSmallest = Integer.MAX_VALUE;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] < smallest) {
				smallest = secondSmallest;
				secondSmallest = arr[i];
			} else if (arr[i] < secondSmallest) {
				secondSmallest = arr[i];
			}
		}
		System.out.println(secondSmallest);
	}

}

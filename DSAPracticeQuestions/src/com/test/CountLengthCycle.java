package com.test;

import java.util.HashSet;
import java.util.Set;

public class CountLengthCycle {

	public static int countLengthOfCycle(int[] arr, int startIndex) {
		Set<Integer> intSet = new HashSet<Integer>();
		int counter = 0;
		while (startIndex < arr.length) {
			if (!intSet.add(startIndex)) {
				return counter;
			}
			startIndex = arr[startIndex];
			counter++;
		}
		return -1;
	}

	public static void main(String[] args) {

		boolean testsPassed = true;

		testsPassed &= countLengthOfCycle(new int[] { 1, 0 }, 0) == 2;
		testsPassed &= countLengthOfCycle(new int[] { 1, 2, 0 }, 0) == 3;
		testsPassed &= countLengthOfCycle(new int[] { 1, 3, 0, 4, 2 }, 0) == 5;

		if (testsPassed) {
			System.out.println("Test passed.");
		} else {
			System.out.println("Test failed.");
		}

	}

}

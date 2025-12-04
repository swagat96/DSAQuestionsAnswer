package com.test;

public class SubArrayExceedsSum {

	public static int subArrayExceedsSum(int arr[], int target) {
		int sum = 0, minLength = Integer.MAX_VALUE, start = 0;
		for (int end = 0; end < arr.length; end++) {
			sum += arr[end];
			while (sum >= target) {
				minLength = Math.min(minLength, end - start + 1);
				sum -= arr[start];
				start++;
			}
		}
		return minLength == Integer.MAX_VALUE ? -1 : minLength;
	}

	/**
	 * Execution entry point.
	 */
	public static void main(String[] args) {
		boolean result = true;
		int[] arr = { 1, 2, 3, 4 };
		result = result && subArrayExceedsSum(arr, 6) == 2;
		result = result && subArrayExceedsSum(arr, 12) == -1;

		if (result) {
			System.out.println("All tests pass\n");
		} else {
			System.out.println("There are test failures\n");
		}
	}
}

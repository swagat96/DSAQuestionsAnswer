package com.test;

import java.util.Arrays;

public class FindPairForSum {

	public static void main(String[] args) {
		int[] arr = { 2, 4, 5, 8, 9, 1 };
		int target = 9;
		/*for (int i = 0; i < arr.length-1; i++) {
			if (sum > arr[i]) {
				int num2 = sum - arr[i];
				Arrays.sort(arr);
				int index = Arrays.binarySearch(arr, num2);
				if (index >= 0) {
					System.out.println("Pair is {" + arr[i] + ", " + arr[index] + "}");
				}
			}
		}*/
		Arrays.sort(arr);
		int left =0,right=arr.length-1;
		while(left<right) {
			int sum = arr[left]+arr[right];
			if(sum == target) {
				System.out.println("Pair is {" + arr[left] + ", " + arr[right] + "}");
				left++;
				right--;
			} else if(sum<target) {
				left++;
			} else {
				right--;
			}
		}
	}

}

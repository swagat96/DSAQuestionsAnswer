package com.test;

public class SmallestNumber {

	public static void main(String[] args) {
		int[] arr = { 12,10,4,6,2,7 };
		int smallestNumber = Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<smallestNumber) {
				smallestNumber=arr[i];
			}
		}
		System.out.println(smallestNumber);
	}

}

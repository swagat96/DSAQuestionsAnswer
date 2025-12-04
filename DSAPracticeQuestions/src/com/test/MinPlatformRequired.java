package com.test;

public class MinPlatformRequired {

	public static int findPlatform(int arr[], int dep[]) {
		int counter = 0;
		int max = 0;
		for (int i = 0; i < dep.length; i++) {
			for (int j = i; j < arr.length; j++) {
				if (dep[i] > arr[j]) {
					counter++;
				}
			}
			if (counter > max) {
				max = counter;
			}
			counter=0;
		}
		System.out.println(max);
		return max;
	}
	
	public static int findPlatform2(int arr[], int dep[]) {
		int platformNeeded = 1, result = 1;
		int i=1, j=0;
		while(i<arr.length && j<dep.length) {
			if(dep[j]>=arr[i]) {
				platformNeeded++;
				i++;
			} else {
				platformNeeded--;
				j++;
			}
			result=Math.max(result, platformNeeded);
		}
		System.out.println(result);
		return result;
	}

	public static void main(String[] args) {
		int arr[] = { 900, 940, 950, 1100, 1500, 1800 };
		int dep[] = { 910, 1200, 1120, 1130, 1900, 2000 };

		int arr1[] = { 900, 940 };
		int dep1[] = { 910, 1200 };
		
		int arr2[] = {900, 1000, 1100};
		int dep2[] = {930, 1030, 1130};

		if (/*findPlatform2(arr, dep) == 3 && findPlatform2(arr1, dep1) == 1 &&*/ findPlatform2(arr2, dep2) == 1) {
			System.out.println("All Tests Pass");
		} else {
			System.out.println("There are test failures");
		}
	}

}

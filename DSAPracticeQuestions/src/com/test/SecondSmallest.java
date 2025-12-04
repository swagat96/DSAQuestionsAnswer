package com.test;

public class SecondSmallest {

	public static void main(String[] args) {
		int[] a = { 0 };
		int[] b = { 1,10,4,6,2,7 };

		boolean result = true;
		result &= secondSmallest(a) == 0;
		result &= secondSmallest(b) == 2;

		if (result) {
			System.out.println("Pass");
		} else {
			System.out.println("Fail");
		}

	}
	
	public static int secondSmallest(int[] x) {
		if(x.length<2) {
			return x[0];
		}
		
		int smallestInteger = Integer.MAX_VALUE;
		int secondSmallest = Integer.MAX_VALUE;
		
		for(int i=0;i<x.length;i++) {
			int element = x[i];
			if(element<smallestInteger) {
				secondSmallest = smallestInteger;
				smallestInteger = element;
			} else if(element<secondSmallest) {
				secondSmallest = element;
			}
		}
		
		return secondSmallest;
	}

}

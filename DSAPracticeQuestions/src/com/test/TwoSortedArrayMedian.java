package com.test;

public class TwoSortedArrayMedian {

	public static double logic(int[] A, int[] B) {
		int[] C = new int[A.length + B.length];

		for (int i = 0; i < A.length; i++) {
			C[i] = A[i];
		}

		for (int i = 0; i < B.length; i++) {
			C[A.length + i] = B[i];
		}

		for (int i = 0; i < C.length; i++) {
			for (int j = i + 1; j < C.length; j++) {
				if (C[i] > C[j]) {
					int temp = C[i];
					C[i] = C[j];
					C[j] = temp;
				}
			}
		}

		return findMedianPoint(C, C.length);
	}

	private static double findMedianPoint(int[] A, int length) {
		double medianPoint;
		if (length % 2 == 0) {
			int medianPoint1 = (length / 2) - 1;
			int medianPoint2 = medianPoint1 + 1;
			medianPoint = (A[medianPoint1] + A[medianPoint2]) / 2.0;
		} else {
			int medianPoint1 = (length / 2) - 1;
			medianPoint = A[medianPoint1 + 1];
		}
		return medianPoint;
	}

	public static boolean pass() {
		boolean result = true;
		result = result && logic(new int[] { 1, 3 }, new int[] { 2, 4 }) == 2.5;
		return result;
	};

	public static void main(String[] args) {
		if (pass()) {
			System.out.println("pass");
		} else {
			System.out.println("some failures");
		}
	}

}

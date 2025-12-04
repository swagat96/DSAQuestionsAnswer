package com.test;

import java.util.Arrays;

public class MergeInterval {

	public static void main(String[] args) {
		int[][] intervals = { { 2, 3 }, { 1, 5 }, { 6, 8 } };

		// Step 1: Sort manually (Bubble sort)
		for (int i = 0; i < intervals.length - 1; i++) {
			for (int j = 0; j < intervals.length - i - 1; j++) {
				if (intervals[j][0] > intervals[j + 1][0]) {
					int[] temp = intervals[j];
					intervals[j] = intervals[j + 1];
					intervals[j + 1] = temp;
				}
			}
		}

		// Step 2: Merge intervals
		int start = intervals[0][0];
		int end = intervals[0][1];

		System.out.print("Merged intervals: ");

		for (int i = 1; i < intervals.length; i++) {
			if (intervals[i][0] <= end) {
				// Overlap — extend the end
				end = Math.max(end, intervals[i][1]);
			} else {
				// No overlap — print previous and reset
				System.out.print("[" + start + "," + end + "] ");
				start = intervals[i][0];
				end = intervals[i][1];
			}
		}

		// Print the last merged interval
		System.out.print("[" + start + "," + end + "]");
	}

}

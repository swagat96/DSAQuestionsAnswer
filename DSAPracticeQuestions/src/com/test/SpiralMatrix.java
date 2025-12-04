package com.test;

public class SpiralMatrix {

	public static void main(String[] args) {
		int[][] matrix = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

		int top = 0, bottom = matrix.length - 1;
		int right = matrix[0].length - 1;
		for (int i = 0; i <= right; i++) {
			System.out.print(matrix[top][i] + " ");
		}
		top++;// 1
		for (int i = top; i <= right; i++) {
			System.out.print(matrix[i][right] + " ");
		}
		right--;// 1

		for (int i = right; i >= 0; i--) {
			System.out.print(matrix[bottom][i] + " ");
		}
		bottom--;

		for (int i = 0; i <= bottom; i++) {
			System.out.print(matrix[bottom][i] + " ");
		}

	}

}

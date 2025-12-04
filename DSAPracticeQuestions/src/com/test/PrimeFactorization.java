package com.test;

import java.util.ArrayList;
import java.util.List;

public class PrimeFactorization {

	public static void main(String[] args) {
		int n = 16;
		List<Integer> arrList = new ArrayList<>();
		int i = 2;
		while (i < n) {
			if (n % i == 0) {
				n = n / i;
				arrList.add(i);
			} else {
				i++;
			}
		}
		if (i == n) {
			arrList.add(i);
		}
		System.out.println(arrList);
	}

}

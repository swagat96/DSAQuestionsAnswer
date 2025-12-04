package com.test;

public class PlusMinus {

	public static void main(String[] args) {
		String str = "minusplusminusplusabcd";

		int counter = 0;
		StringBuilder builder = new StringBuilder();
		while (counter < str.length()) {
			if (str.startsWith("minus", counter)) {
				builder.append("-");
				counter = counter + 5;
			} else if (str.startsWith("plus", counter)) {
				builder.append("+");
				counter = counter + 4;
			} else {
				counter++;
			}
		}
		System.out.println(builder.toString());
	}

}

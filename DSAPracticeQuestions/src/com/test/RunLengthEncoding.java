package com.test;

public class RunLengthEncoding {

	public static String rle(String input) {
		if(input.length()==0) {
			return "";
		}
		StringBuilder builder = new StringBuilder();
		int counter = 1;
		for (int i = 1; i < input.length(); i++) {
			if (input.charAt(i) == input.charAt(i - 1)) {
				counter++;
			} else {
				builder.append(String.valueOf(input.charAt(i-1))).append(counter);
				counter = 1;
			}
		}
		builder.append(String.valueOf(input.charAt(input.length()-1))).append(counter);
		return builder.toString();
	}

	public static void main(String[] args) {

		if ("a2".equals(rle("aa")) && "".equals(rle("")) && "a2b3".equals(rle("aabbb")) && "a2b3a3b1a1b1a1b1a1b1".equals(rle("aabbbaaabababab"))) {
			System.out.println("Passed");
		} else {
			System.out.println("Failed");
		}
	}

}

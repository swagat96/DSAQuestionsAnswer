package com.test;

public class ReverseWordInString {

	public static void main(String[] args) {
		String str = "Hey! Hi there.";
		String strArr[] = str.split(" ");
		StringBuilder builder = new StringBuilder();
		for (int i = 0; i < strArr.length; i++) {
			builder.append(new StringBuilder(strArr[i]).reverse());
			if (i != str.length() - 1) {
				builder.append(" ");
			}
		}
		System.out.println(builder.toString());
	}

}

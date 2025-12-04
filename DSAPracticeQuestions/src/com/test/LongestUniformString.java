package com.test;

public class LongestUniformString {

	public static void main(String[] args) {
		
		String str = "aabbccaaa";
		
		//Own Solution. Time Complexity: O(n), Space Complexity: O(n)
		char chArray[] = str.toCharArray();
		String subString = "";
		String longestSubstring = "";
		int counter = 1;
		for (int i = 0; i < chArray.length - 1; i++) {
			if (chArray[i] == chArray[i + 1]) {
				counter++;
			} else {
				subString = str.substring(i + 1 - counter, i + 1);
				if (subString.length() > longestSubstring.length()) {
					longestSubstring = subString;
				}
				counter = 1;
			}
		}
		//System.out.println(longestSubstring);
		
		//Optimize Solution. Time Complexity: O(n), Space Complexity: O(1)
		int maxLen =1, maxStart=0, currLen=1, currStart=0;
		for(int i =1;i<chArray.length;i++) {
			if(chArray[i] == chArray[i-1]) {
				currLen++;
			} else {
				if(currLen>maxLen) {
					maxLen=currLen;
					maxStart=currStart;
				}
				currLen=1;
				currStart=i;
			}
		}
		
		if(currLen>maxLen) {
			maxLen=currLen;
			maxStart = currStart;
		}
		
		System.out.println(maxStart+ " "+maxLen);
	}

}

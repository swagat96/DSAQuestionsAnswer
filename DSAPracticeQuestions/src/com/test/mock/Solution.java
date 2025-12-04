package com.test.mock;

import java.util.ArrayList;
import java.util.List;

public class Solution {
	 
	  
	   // Input two words returns the shortest distance between their two midpoints in number of characters
	   // Words can appear multiple times in any order and should be case insensitive.
	   // E.g. for the document="Example we just made up"
	   //   shortestDistance( document, "we", "just" ) == 4
		public static double shortestDistance(String document, String word1, String word2) {
			String doc = document.toLowerCase();
			String w1= word1.toLowerCase(); // we
			String w2= word2.toLowerCase(); // just
			
			List<Double> mid1 = getMidPoints(w1, doc); //we
			List<Double> mid2 = getMidPoints(w2, doc);
			double shortest = document.length();
			for (double m1 : mid1) {
				for (double m2 : mid2) {
					shortest = Math.min(shortest, Math.abs(m1-m2));
				}
			}
			
			return shortest;
		}

		private static List<Double> getMidPoints(String word, String document) {
			List<Double> list = new ArrayList<Double>();
			int index = 0;
			while ((index = document.indexOf(word, index)) != -1) {
				list.add(index + (word.length() / 2.0));
				index = index + word.length();
			}
			return list;
		}
	 
	  public static boolean pass() {
	    return  shortestDistance(document, "and", "graphic") == 6d &&
	        shortestDistance(document, "transfer", "it") == 14d &&
	        shortestDistance(document, "Design", "filler" ) == 25d ;
	  }
	 
	  public static void main(String[] args) {
	    if (pass()) {
	      System.out.println("Pass");
	    } else {
	      System.out.println("Some Fail");
	    }
	  }
	 
	  private static final String document;
	  static{
	    StringBuffer sb = new StringBuffer();
	    sb.append("In publishing and graphic design, lorem ipsum is a filler text commonly used to demonstrate the graphic elements");
	    sb.append(" lorem ipsum text has been used in typesetting since the 1960s or earlier, when it was popularized by advertisements");
	    sb.append(" for Letraset transfer sheets. It was introduced to the Information Age in the mid-1980s by Aldus Corporation, which");
	 
	    document = sb.toString();
	  }
	}

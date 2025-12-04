package com.test;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeStore {

	public static void main(String[] args) {
		Deque<String> strDeque = new ArrayDeque<String>();
		strDeque.add("Apple");
		strDeque.add("Orange");

		strDeque.addLast("Grapes");
		strDeque.addLast("Cherry");

		strDeque.addFirst("Banana");
		strDeque.addFirst("Gawva");

		System.out.println(strDeque.getFirst());
		System.out.println(strDeque.getLast());
	}

}

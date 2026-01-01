package com.collectionframework2;

import java.util.HashMap;

public class GetOrDefaultExample {
	public static void main(String[] args) {

		HashMap<String, Integer> map = new HashMap<>();

		map.put("Apple", 10);
		map.put("Banana", 5);

		// Key exists
		System.out.println(map.getOrDefault("Apple", 0));

		// Key does NOT exist
		System.out.println(map.getOrDefault("Orange", 0));
	}
}

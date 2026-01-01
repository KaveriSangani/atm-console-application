package com.collectionframework;

import java.util.Arrays;
import java.util.List;

public class RemoveEvenNumbers {

	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(1, 2, 2, 4, 5, 7, 8, 6);

//		num.add(123);
		for (int i = 0; i < num.size(); i++) {
			if (num.get(i) % 2 != 0) {
				System.out.println(num.get(i));
			}
		}
	}

}

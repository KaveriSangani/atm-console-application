package com.collectionframework3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionSort {

	public static void main(String[] args) {
		List<Integer> c=new ArrayList<>();
		c.add(10);
		c.add(5);
		c.add(9);
		c.add(19);
		c.add(23);
		c.add(1);
		c.add(15);
		c.add(7);
		c.add(20);
		Collections.sort(c);
		System.out.println(c);
		System.out.println("min element : "+Collections.min(c));
		System.out.println("max element : "+Collections.max(c));
		
	}

}

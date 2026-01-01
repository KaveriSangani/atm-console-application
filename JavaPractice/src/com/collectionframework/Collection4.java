package com.collectionframework;

import java.util.ArrayList;
import java.util.Collection;

public class Collection4 {

	public static void main(String[] args) {
		Collection<Integer> c1=new ArrayList<>();
		c1.add(10);
//		c1.add(12);
//		c1.add(43);
		System.out.println(c1.hashCode());
		System.out.println(c1.isEmpty());
		
		Collection<Integer> c2=new ArrayList<>();
//		c2.add(10);
		c2.add(12);
//		c2.add(43);
		System.out.println(c2.hashCode());
		
		System.out.println(c1.equals(c2));
	}

}

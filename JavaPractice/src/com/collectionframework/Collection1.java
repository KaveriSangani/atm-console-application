package com.collectionframework;

import java.util.ArrayList;
import java.util.Collection;

public class Collection1 {

	public static void main(String[] args) {
		Collection<Integer> c1=new ArrayList<>();
		c1.add(10);
		c1.add(10);
		c1.add(10);
		c1.add(20); //internally This primitive data type is converting to wrapper object
		c1.add(30);
		c1.add(40);
		c1.add(50);
		c1.add(67);
		c1.add(12);
		c1.add(26);
//		c1.add("valli");
//		c1.add("ishu");
		
		System.out.println(c1);

	}

}

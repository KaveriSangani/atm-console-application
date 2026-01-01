package com.collectionframework2;

import java.util.HashMap;
import java.util.Map;

public class MapDemo2 {

	public static void main(String[] args) {
		Map<Integer,String> m=new HashMap<>();
		m.put(7, "Dhoni");
		m.put(18, "Kohli");
		m.put(45, "Rohit");
		m.put(10, "Sachin");
		m.put(1, "Rahul");
		m.put(77, "Gill");
		m.put(33, "Pandya");
		m.put(32, "Pandya");
		
		System.out.println(m.put(4, "bhavani"));
		System.out.println(m.put(18, "virat"));
		System.out.println(m.put(7, "cool"));
		System.out.println(m);
		
	}

}

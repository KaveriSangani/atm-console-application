package com.collectionframework;

import java.util.LinkedHashSet;
import java.util.Set;

public class SetDemo1 {

	public static void main(String[] args) {
		Set<Integer> s=new LinkedHashSet<>();
		s.add(10);
		s.add(10);
		s.add(10);
		s.add(12);
		s.add(18);
		s.add(23);
		s.add(29);
		s.add(51);
//		s.put(23);
		s.add(60);
		System.out.println(s);
		
	}

}

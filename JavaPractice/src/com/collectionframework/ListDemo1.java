package com.collectionframework;

import java.util.ArrayList;
import java.util.List;

public class ListDemo1 {

	public static void main(String[] args) {
		List<Integer> l=new ArrayList<>();
		l.add(10);
		l.add(10);
		l.add(12);
		l.add(34);
		l.add(25);
		l.add(56);
		l.add(17);
		l.add(11);
		l.add(20);
		l.add(null);
		
		
		
		l.add(0, null);
		System.out.println(l);

	}

}

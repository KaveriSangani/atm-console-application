package com.collectionframework;

import java.util.ArrayList;
import java.util.List;

public class ListDemo2 {

	public static void main(String[] args) {
		List<Integer> l=new ArrayList<>();
		
		System.out.println(l.size());
		
		l.add(0,18);
		l.add(12);
		l.add(2,24);
		l.add(1,27);
		l.add(20);
		l.add(1,30);
		
		System.out.println(l);
		
		

	}

}

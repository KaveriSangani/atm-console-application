package com.collectionframework;

import java.util.ArrayList;
import java.util.List;


public class ListDemo5 {

	public static void main(String[] args) {
		List<Integer> l=new ArrayList<>();
		l.add(10);
		l.add(13);
		l.add(16);
		l.add(30);
		l.add(10);
		l.add(60);
		l.add(10);
		l.add(14);
		l.add(19);
		l.add(28);
		l.add(27);
		System.out.println(l);
		
		List<Integer> l1=l.subList(0, 4);
		System.out.println(l1);
		
		System.out.println(l.size());
	}

}

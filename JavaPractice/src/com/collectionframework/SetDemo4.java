package com.collectionframework;

import java.util.NavigableSet;
import java.util.TreeSet;

public class SetDemo4 {

	public static void main(String[] args) {
		NavigableSet<Object> ns=new TreeSet<>();
		ns.add(300);
		ns.add(200);
		ns.add(100);
//		ns.add(400);
		ns.add(700);
//		ns.add(500);
		ns.add(200);
		ns.add(800);
		
//		Returns the least element in this set greater than or equal to the given element, or null if there is no such element.
		System.out.println(ns.ceiling(400));
		
//		Returns the greatest element in this set less than or equal to the given element, or null if there is no such element.
		System.out.println(ns.floor(600));
		
//		Returns the least element in this set strictly greater than the given element, or null if there is no such element.
		System.out.println(ns.higher(500));
		
//		Returns the greatest element in this set strictly less than the given element, or null if there is no such element.
		System.out.println(ns.lower(200));
		
		System.out.println(ns.descendingSet());
		
		

	}

}

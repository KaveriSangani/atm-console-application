package com.collectionframework;

import java.util.SortedSet;
import java.util.TreeSet;

public class SetDemo3 {

	public static void main(String[] args) {
		SortedSet<Object> ns=new TreeSet<>();
		ns.add(300);
		ns.add(200);
		ns.add(100);
		ns.add(400);
		ns.add(700);
		ns.add(500);
		ns.add(200);
		ns.add(800);
		
//		Returns the first (lowest) element currently in this set.
		System.out.println(ns.first()); //100
		
//		Returns the last (highest) element currently in this set.
		System.out.println(ns.last()); //800
		
		
		System.out.println(ns.subSet(100, 400)); //100 200 300
		
//		Returns a view of the portion of this set whose elements are strictly less than toElement. 
		System.out.println(ns.headSet(400)); //100 200 300
		
//		Returns a view of the portion of this set whose elements are greater than or equal to fromElement
		System.out.println(ns.tailSet(400)); //400 500 700 800
		System.out.println(ns);
	}

}

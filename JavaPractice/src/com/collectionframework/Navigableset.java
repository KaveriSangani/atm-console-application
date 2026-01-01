package com.collectionframework;

import java.util.Arrays;
import java.util.NavigableSet;
import java.util.TreeSet;

public class Navigableset {

	public static void main(String[] args) {
		NavigableSet<Integer> ns=new TreeSet<>(Arrays.asList(12,46,69,47,21,15,10));
		NavigableSet<Integer> ds=new TreeSet<>();
		System.out.println(ns);
		ds=ns.descendingSet();
		System.out.println(ds);
		
		System.out.println(ns.ceiling(25));

	}
}

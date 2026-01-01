package com.collectionframework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListDemo4 {
	public static void main(String args[]) {
		List<String> items = new ArrayList<>();

		items.add("Kohli");
		items.add("Rohit");
		items.add("Rahul");
		items.add("Gaikwd");
		items.add("Dhoni");
		items.set(1, "Sharma");
		items.add(2, "Virat");
		items.remove("Dhoni");

		/*
		 * System.out.println("********************"); //using For Loop for(int
		 * i=0;i<items.size();i++) { System.out.println(items.get(i)); }
		 * 
		 * System.out.println("**********************"); //using forEach Loop for(String
		 * name:items) { System.out.println(name); }
		 */

		//3) using iterator
		System.out.println("*********************");
		Iterator<String> itr = items.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		
		
		//4) using listIterator
		System.out.println("***********************");
		ListIterator litr=items.listIterator();
		
		while (litr.hasNext()) {
			System.out.println(litr.next());
		}
		System.out.println("****************************");
		while(litr.hasPrevious()) {
			System.out.println(litr.previous());
		}

	}
}

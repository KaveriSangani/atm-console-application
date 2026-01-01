package com.collectionframework;

import java.util.ArrayList;
import java.util.List;

public class ListDemo3 {

	public static void main(String[] args) {
		
		List<Integer> i=new ArrayList<>();
		i.add(10);
		i.add(23);
		i.add(13);
		i.add(8);
		i.add(30);
		
		i.remove(i.indexOf(8));
		System.out.println(i);
		System.out.println(i.get(3));
		
		
		List<String> items=new ArrayList<>();
		
		items.add("Kohli");
		items.add("Rohit");
		items.add("Rahul");
		items.add("Gaikwd");
		items.add("Dhoni");
		
		items.set(1, "Sharma");
		items.add(2,"Virat");
		System.out.println(items);
		
		

	}

}

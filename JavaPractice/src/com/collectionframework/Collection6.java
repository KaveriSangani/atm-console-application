package com.collectionframework;

import java.util.ArrayList;
import java.util.Collection;

public class Collection6 {

	public static void main(String[] args) {
		Collection<String> fruits=new ArrayList<>();
		fruits.add("Orange");
		fruits.add("Mango");
		fruits.add("Banana");
		fruits.add("Grapes");
		fruits.add("Apple");
		
		
		Collection<String> veggies=new ArrayList<>();
		veggies.add("Tomato");
		veggies.add("Brinjal");
		veggies.add("Potato");
		veggies.add("Banana");
		veggies.add("Ladies-Fingure");
		
		fruits.retainAll(veggies);
		System.out.println(fruits);
		System.out.println(fruits.size());
		
		
		//converting collection to array
		Object[] obj=veggies.toArray();
		for(Object o:obj) {
			System.out.println(o);
		}

	}

}

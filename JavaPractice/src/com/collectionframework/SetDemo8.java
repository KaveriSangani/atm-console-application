package com.collectionframework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SetDemo8 {

	public static void main(String[] args) {
		
		List<String> l1=new ArrayList<>();
		l1.add("Virat");
		l1.add("Rohit");
		l1.add("Rahul");
		l1.add("Jadeja");
		l1.add("Dhoni");
		System.out.println(l1);
		Collections.sort(l1);
		System.out.println(l1);
		System.out.println("*********************");
		
		List<Integer> l=new ArrayList<>();
		l.add(10);
		l.add(8);
		l.add(30);
		l.add(40);
		l.add(50);
		l.add(15);
		l.add(18);
		System.out.println(l);
		Collections.sort(l);
		System.out.println(l);
		
		
		
		
		
		

	}

}

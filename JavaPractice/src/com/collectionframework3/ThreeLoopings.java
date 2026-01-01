package com.collectionframework3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ThreeLoopings {

	public static void main(String[] args) {
		List<Integer> l=new ArrayList<>();
		l.add(10);
		l.add(12);
		l.add(9);
		l.add(37);
		l.add(2);
		l.add(29);
		System.out.println(l);
		
		for(int i=0;i<l.size();i++) {
			System.out.println(l.get(i));
		}
		
		System.out.println("**************************");
		
		for(int l1:l) {
			System.out.println(l1);
		}
		
		System.out.println("**************************");
		
		Iterator<Integer> itr=l.iterator();
		while(itr.hasNext()) {
			int n=itr.next();
			System.out.println(n);
		}
		

	}

}

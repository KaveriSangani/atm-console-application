package com.collectionframework;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Collection5 {

	public static void main(String[] args) {
		Collection<String> c1=new ArrayList<>();
		c1.add("Rohit");
		c1.add("Virat");
		c1.add("K L Rahul");
		c1.add("Siraj");
		c1.add("BUmrha");
		c1.add("jadeja");
//		System.out.println(c1);
		
		c1.remove("Siraj");
		
		Iterator<String> itr=c1.iterator();
		
		while(itr.hasNext()) {
//			System.out.println(itr.next());
			if(itr.next().equals("jadeja")) {
				itr.remove();
			}
		}
		System.out.println(c1);
//		System.out.println("*********************");
//		for(String c:c1) {
//			System.out.println(c);
//		}
		
	}

}

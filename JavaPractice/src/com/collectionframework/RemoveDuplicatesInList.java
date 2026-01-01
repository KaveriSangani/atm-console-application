package com.collectionframework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class RemoveDuplicatesInList {

	public static void main(String[] args) {
//		List<Integer> l=new ArrayList<>(Arrays.asList(12,32,12,5,3,8,5));
//		List<Integer> d=new ArrayList<>();
//		Iterator<Integer> itr=l.iterator();
//		while(itr.hasNext()) {
//			Integer n=itr.next();
//			if(!d.contains(n)) {
//				d.add(n);
//			}
//		}
//		System.out.println(d);
//		
//	}
//	
	
	

	    List<Integer> l = new ArrayList<>(Arrays.asList(12, 32, 12, 5, 3, 8, 5));

	    Set<Integer> seen = new HashSet<>();
	    List<Integer> duplicates = new ArrayList<>();

	    Iterator<Integer> itr = l.iterator();

	    while (itr.hasNext()) {
	        Integer n = itr.next();

	        if (seen.contains(n)) {
	            if (!duplicates.contains(n)) {
	                duplicates.add(n);
	            }
	        } else {
	            seen.add(n);
	        }
	    }

	    System.out.println(duplicates);
	}


}

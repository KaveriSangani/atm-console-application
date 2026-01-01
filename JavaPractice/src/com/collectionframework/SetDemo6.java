package com.collectionframework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class SetDemo6 {

	public static void main(String[] args) {
		List<Integer> list=new ArrayList<>( Arrays.asList(10, 20, 30, 10, 20, 40, 50, 30));
		Set<Integer> s=new HashSet<>();
		Set<Integer> d=new HashSet<>();
		Iterator<Integer> itr=list.iterator();
		while(itr.hasNext()) {
			Integer n=itr.next();
			if(s.contains(n)) {
				if(!d.contains(n)) {
					d.add(n);
				}
			}
			else {
				s.add(n);
			}
		}
		System.out.println(d);

	}

}

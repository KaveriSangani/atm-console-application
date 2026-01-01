package com.collectionframework;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class RepeatedElements {

	public static void main(String[] args) {
		int[] arr= {2,4,6,4,7,2,9,6};
		HashSet<Integer> s=new HashSet<>();
		HashSet<Integer> r=new HashSet<>();
		for(int a:arr) {
			if(!s.add(a)) {
				r.add(a);
			}			
		}
		System.out.println(r);
	}
}

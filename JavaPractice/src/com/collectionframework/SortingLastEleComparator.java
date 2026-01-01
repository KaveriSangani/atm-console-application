package com.collectionframework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortingLastEleComparator {

	public static void main(String[] args) {
		List<Integer> l=new ArrayList<>(Arrays.asList(23,49,12,26,18,11));
		
		Comparator<Integer> c=new Comparator<Integer>() {

			@Override
			public int compare(Integer o1, Integer o2) {
				
				return -((o1%10)-(o2%10));
			}
			
		};
		Collections.sort(l,c);
		System.out.println(l);

	}

}

package com.collectionframework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RemoveDup {

	public static void main(String[] args) {
		List<Integer> l = new ArrayList<>(Arrays.asList(12, 43, 23, 12, 45, 23, 56, 12));
//		System.out.println("Original list " + l);

		Set<Integer> set = new HashSet<>();
		Set<Integer> d= new HashSet<>();
		List<Integer> uniqueList = new ArrayList<>();

//		System.out.println("After removing duplicates: " + uniqueList);
		
		for (Integer num : l) { //12 43 23 12 45 23 56 12
            if (!set.add(num)) { //12 43 23 45 56
                d.add(num); //12 23
            }
           
        }
		System.out.println(d);
	}

}

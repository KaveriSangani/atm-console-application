package com.collectionframework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

public class RemoveAddDisplay1 {

	public static void main(String[] args) {
		List<Integer> l = new ArrayList<>(Arrays.asList(12, 43, 23, 12, 45, 23, 56, 12));
		System.out.println("Original list " + l);

//		HashSet<Integer> set = new HashSet<>(l);
//		List<Integer> uniqueList = new ArrayList<>(set);
//
//		System.out.println("After removing duplicates: " + uniqueList);
		
		//************************************
		
		List<Integer> u = new ArrayList<>();
		Iterator<Integer> itr = l.iterator();
		while (itr.hasNext()) {
			Integer n = itr.next();
			if (!u.contains(n)) {
				u.add(n);
			}
		}
		System.out.println("after removing duplicates :" + u);
		
		//***********************************
		
		u.add(2, 14);
		System.out.println("after adding " + u);
		
		//***********************************
		
		Stack<Integer> s = new Stack<>();
		Iterator<Integer> itr1 = u.iterator();
		while (itr1.hasNext()) {
			Integer n = itr1.next();
			s.push(n);
		}
		while (!s.isEmpty()) {
			System.out.print(s.pop() + " ");
		}
		

	}

}

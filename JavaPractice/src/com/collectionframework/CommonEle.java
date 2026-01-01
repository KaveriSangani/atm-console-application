package com.collectionframework;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CommonEle {

	public static void main(String[] args) {
		Set<Integer> s1=new HashSet<>(Arrays.asList(12,4,8,9,1,11));
		Set<Integer> s2=new HashSet<>(Arrays.asList(23,54,8,2,67,4));
		s1.retainAll(s2);
		System.out.println(s1);
		

	}

}

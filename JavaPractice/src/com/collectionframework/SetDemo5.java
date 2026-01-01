package com.collectionframework;

import java.util.Arrays;
import java.util.HashSet;

import java.util.Set;

public class SetDemo5 {

	public static void main(String[] args) {
		Set<Integer> s1=new HashSet<>(Arrays.asList(3,5,1,8,9,2));
		Set<Integer> s2=new HashSet<>(Arrays.asList(5,12,4,7,6,1));
		
		
		s1.addAll(s2);
		System.out.println(s1);
		

	}

}

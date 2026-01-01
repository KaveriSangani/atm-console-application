package com.collectionframework3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicates {

	public static void main(String[] args) {
		List<Integer> l=new ArrayList<>(Arrays.asList(10,20,10,30,20));
		Set<Integer> hs=new HashSet<>(l);
		Set<Integer> ls=new LinkedHashSet<>(l);
		System.out.println(hs);
		System.out.println(ls);
		

	}

}

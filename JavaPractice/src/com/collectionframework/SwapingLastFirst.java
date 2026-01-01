package com.collectionframework;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class SwapingLastFirst {

	public static void main(String[] args) {
		List<Integer> l=new LinkedList<>(Arrays.asList(2,4,6,1,8,5,9));
		System.out.println(l);
		int s=l.size()-1;
		Integer f=l.get(0);
		Integer l1=l.get(s);
		
		l.set(0, l1);
		l.set(s, f);
		
		System.out.println(l);
	}

}

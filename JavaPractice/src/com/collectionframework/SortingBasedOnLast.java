package com.collectionframework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SortingBasedOnLast {

	public static void main(String[] args) {
		List<Integer> l=new ArrayList<>(Arrays.asList(23,49,12,26,18,11));
		
		
		for(int i=0;i<l.size();i++) {
			for(int j=0;j<l.size();j++) {
				if(l.get(i)%10<l.get(j)%10) {
					int temp=l.get(i);
					l.set(i, l.get(j));
					l.set(j, temp);
				}
			}
		}
		System.out.println(l);
	}



}

package com.collectionframework3;

import java.util.ArrayList;
import java.util.List;

public class MinMaxWithoutPreD {

	public static void main(String[] args) {
		List<Integer> l=new ArrayList<>();
		l.add(10);
		l.add(7);
		l.add(23);
		l.add(18);
		l.add(3);
		l.add(28);
		l.add(19);
		l.add(24);
		int min=l.get(0);
		int max=l.get(0);
		for(int i=0;i<l.size();i++) {
			int current=l.get(i);
			if(current<min) {
				min=current;
			}
			if(current>max) {
				max=current;
			}
		}
		System.out.println(l);
		System.out.println("min element : "+min);
		System.out.println("max element : "+max);

	}

}

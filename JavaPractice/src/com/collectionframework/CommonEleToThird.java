package com.collectionframework;

import java.util.ArrayList;
import java.util.Arrays;


public class CommonEleToThird {

	public static void main(String[] args) {
		ArrayList<Integer> num=new ArrayList<>(Arrays.asList(1,4,2,8,6,4,9));
		ArrayList<Integer> num1=new ArrayList<>(Arrays.asList(3,2,98,8,34,12,11));
		ArrayList<Integer> num2=new ArrayList<>();
		
		for(int i=0;i<num.size();i++) {
			for(int j=0;j<num1.size();j++) {
				if(num.get(i)==num1.get(j)) {
					num2.add(num.get(i));
				}
			}
		}
		System.out.println(num2);
		
	}

}

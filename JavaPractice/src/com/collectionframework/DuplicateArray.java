package com.collectionframework;
import java.util.ArrayList;
import java.util.Arrays;

public class DuplicateArray {

	public static void main(String[] args) {
		ArrayList<Integer> num=new ArrayList();
		num.add(1);
		num.add(2);
		num.add(2);
		num.add(3);
		num.add(6);
		num.add(7);
		for(int i=0;i<num.size();i++) {
			int count=0;
			for(int j=i+1;j<num.size();j++) {
				if(num.get(i)==num.get(j)) {
					count++;
				}
			}
			if(count==1) {
				System.out.println(num.get(i));
			}
		}
		
		
	}

}

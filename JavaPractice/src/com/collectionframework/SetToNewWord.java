package com.collectionframework;

import java.util.ArrayList;
import java.util.Arrays;

public class SetToNewWord {

	public static void main(String[] args) {
		ArrayList<String> str=new ArrayList<>(Arrays.asList("valli","shanthi","pavi","sravani","manju","sravya"));
		ArrayList<String> str1=new ArrayList<>();
		for(String s:str) {
			String s1=s.toLowerCase();
			for(int i=0;i<s.length();i++) {
				if(s1.startsWith("s")) {
					s="ishu";
				}
			}
			         
		} 
	}

}

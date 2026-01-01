package com.collectionframework2;

import java.util.HashMap;
import java.util.Map;

public class RepeatedFirstEle {

	public static void main(String[] args) {
		String str="Pogrammingr";
		Map<Character,Integer> r=new HashMap<>();
		
		for(char ch:str.toCharArray()) {
			int count=1;
			if(r.containsKey(ch)) {
				r.put(ch,count+1);
			}
			else {
				r.put(ch, count);
			}	
		}
		System.out.println(r);
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(r.get(ch)>1) {
				System.out.println(ch);
				break;
			}
		}

	}

}

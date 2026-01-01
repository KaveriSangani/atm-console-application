package com.collectionframework;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;


public class MostOccurrenceChar {

	public static void main(String[] args) {
		Map<Character,Integer> m=new HashMap<>();
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		char[] ach=str.toCharArray();
		  for (char ch : ach) {
	            if (m.containsKey(ch)) {
	                m.put(ch, m.get(ch) + 1);
	            } else {
	                m.put(ch, 1);
	            }
	        }
		  System.out.println(m);
		
		Set<Entry<Character,Integer>> entries=m.entrySet();
		
		for(Entry<Character,Integer> entry:entries) {
			System.out.println(entry.getKey()+"-> "+entry.getValue());
			
		}

	}

}

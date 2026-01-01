package com.stringhandling;

public class LongestWord {

	public static void main(String[] args) {
		String s="Java multithreading improves synchronization performance and maintainability";
		int count=0;
		String[] words=s.split("\\s");
		String longest=words[0];
		for(String w:words) {
			if(w.length()>longest.length()) {
				longest=w;
			}
		}
		System.out.println(longest);
	}
}

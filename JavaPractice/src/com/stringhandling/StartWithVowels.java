package com.stringhandling;

public class StartWithVowels {

	public static void main(String[] args) {
		String s="java is simple when you practice";
		String[] arrStr=s.split("\\s");
		for(String str:arrStr) {
			int i=0;
			char c=str.charAt(i);
			if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u') {
				System.out.println(str);
			}
			
		}

	}

}

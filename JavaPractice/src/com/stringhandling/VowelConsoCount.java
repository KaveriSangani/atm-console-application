package com.stringhandling;

public class VowelConsoCount {

	public static void main(String[] args) {
		String str="Programming";
		str=str.toLowerCase();
		int v=0,c=0;
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch>='a' && ch<='z') {
				if(ch=='a' ||ch=='e' ||ch=='i' ||ch=='o' ||ch=='u') {
					v++;
				}
				else {
					c++;
				}
			}
		}
		System.out.println("vowels "+v);
		System.out.println("consonants "+c);
	}

}

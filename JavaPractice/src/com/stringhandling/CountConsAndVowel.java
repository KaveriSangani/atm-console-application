package com.stringhandling;

public class CountConsAndVowel {

	public static void main(String[] args) {
		String str="HelloWorld".toLowerCase();
		int vowels=0;int con=0;
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			if(c>='a' && c<='z') {
				if('a'==c || 'e'==c || 'i'==c||'o'==c||'u'==c) {
					vowels++;
				}else {
					con++;
				}
			}		
		}
		System.out.println("Vowels: "+vowels);
		System.out.println("Consonants: "+con);
	}
}

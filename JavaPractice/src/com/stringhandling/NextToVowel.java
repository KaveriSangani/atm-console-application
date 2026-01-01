package com.stringhandling;

public class NextToVowel {

	public static void main(String[] args) {
		String str="Java is simple";
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			if(c=='a' ||c=='e' ||c=='i' ||c=='o' ||c=='u') {
				char ch=(char) ((int)c+1);
				System.out.print(ch);
			}
			else {
				System.out.print(c);
			}
			
		}

	}

}

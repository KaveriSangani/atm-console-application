package com.stringhandling;

public class WordsinCapsSmall {

	public static void main(String[] args) {
		String str="programming";
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			if(i%2==0) {
				c=str.toUpperCase().charAt(i);
				System.out.print(c+" ");
			}
			else {
				System.out.print(c);
			}
		}
	}

}

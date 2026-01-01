package com.stringhandling;

public class StrimgCombinations {

	public static void main(String[] args) {
		String str="abc";
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			System.out.println(ch);
		}
		for(int i=0;i<str.length();i++) {
			for(int j=i+1;j<str.length();j++) {
				char c1=str.charAt(i);
				char c2=str.charAt(j);
				System.out.println(""+c1+c2);
			}
		}
		System.out.println(str);
	}
}

package com.stringhandling;

public class MergeDigitsAndChar {

	public static void main(String[] args) {
		String str="A1B16FDC5R99";
		String a="";
		String c="";
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(Character.isAlphabetic(ch)) {
				a=a+ch;
			}
			else if(Character.isDigit(ch)) {
				c=c+ch;
			}
		}
		System.out.println(a+c);
	}
}
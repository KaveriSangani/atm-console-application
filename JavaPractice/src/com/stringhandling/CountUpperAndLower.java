package com.stringhandling;

public class CountUpperAndLower {
	public static void main(String args[]) {
		String str="JaVaProGRam";
		int upper=0;int lower=0;
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			if(Character.isUpperCase(c)) {
				upper++;
			}
			else if(Character.isLowerCase(c)) {
				lower++;
			}
		}
		System.out.println("UpperCase: "+upper);
		System.out.println("LowerCase: "+lower);
		
	}
}
//if (c >= 'A' && c <= 'Z') upper++;
//else if (c >= 'a' && c <= 'z') lower++;

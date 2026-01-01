package com.stringhandling;

public class WithoutSplit {

	public static void main(String[] args) {
		String str="java        is simple";
		String s=str.trim();
		int count=0;
		for(int i=0;i<s.length();i++) {
			//char c=str.charAt(i);
			if(s.charAt(i)==' '&& s.charAt(i+1)!=' ') {

				count++;
			}
		}
		System.out.println(count+1);
	}
}

package com.stringhandling;

public class PrintUniqueElements {

	public static void main(String[] args) {
		String str="Programming".toLowerCase();
		int[] freq=new int[256];
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			freq[c]++;
		}
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			if(freq[c]==1) {
				System.out.println(c);
			}
		}
	}

}

package com.stringhandling;

public class ReverseTheWord {

	public static void main(String[] args) {
		String str="How Are you";
		String[] str1=str.split(" ");
		int j=0;
		for(String s:str1) {
			String r="";
			for(int i=0;i<s.length();i++) {
				char c=s.charAt(i);
				r=c+r;
			}
			str1[j]=r;
			j++;
		}
		for(int i=0;i<str1.length;i++) {
			System.out.print(str1[i]+" ");
		}

	}

}

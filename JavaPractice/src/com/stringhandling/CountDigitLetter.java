package com.stringhandling;

public class CountDigitLetter {

	public static void main(String[] args) {
		String str="He!lo123@".toLowerCase();
		int letters=0,digits=0,specialChar=0;
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			if(c>='a' && c<='z') {
				letters++;
			}
			else if(c>='0' && c<='9') {
				digits++;
			}
			else {
				specialChar++;
			}
		}
		System.out.println("letters = "+letters);
		System.out.println("digits = "+digits);
		System.out.println("specialChar = "+specialChar);
		

	}

}

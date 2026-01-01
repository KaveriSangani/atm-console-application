package com.stringhandling;

public class RemoveDigits {

	public static void main(String[] args) {
		String str="jav4 Progr4mm1ng";
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			if(c>='0' && c<'9') {
				continue;
			}
			else {
				System.out.print(c);
			}
		}
	}

}

package com.stringhandling;

public class ArrayOfCharacters {

	public static void main(String[] args) {
		String str="ALL the Best for Collections and will start from next monday";
		char[] ch=str.toCharArray();
		int count=0;
		for(char c:ch) {
			if(Character.isLetter(c)) {
				System.out.println(c);
				count++;
			}
		}
		System.out.println(count);
	}

}

package com.stringhandling;

public class CountNumWords {

	public static void main(String[] args) {
		String s="java is simple when you practice";
		String[] arrStr=s.split("\\s");
		int count=0;
		for(String str:arrStr) {
			System.out.println(str);
			count++;
		}
		System.out.println(count);
	}

}

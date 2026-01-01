package com.stringhandling;

public class ReplaceAllMethod {

	public static void main(String[] args) {
		String str="java is simple in vcube 123";
		System.out.println(str.replace('a','A'));
		System.out.println(str.replace("le", "leeee"));
		System.out.println(str.replace("le", "liiiiii"));
		System.out.println(str.replace("123", "567"));
		System.out.println(str.replaceAll("\\d", "a"));
		
		
		String s="               hello            good            morning               ";
		System.out.println(s.trim());
		System.out.println(s.replaceAll("\\s", ""));
		String s1="abc";
		System.out.println(s1.replaceAll("\\D","1"));
		
		String s2="Sangani Kaveri";
		System.out.println(s2.substring(2,9));
		System.out.println(s2.substring(5));
		System.out.println(s2.subSequence(2, 9));
		
		
	}

}

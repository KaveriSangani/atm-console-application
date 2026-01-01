package com.stringhandling;

public class ConcatenationOfString {

	public static void main(String[] args) {
		String s="sri";
		String s1=" valli";
		System.out.println(s.concat(s1));
		System.out.println(s);
		s=s.concat(s1);
		System.out.println(s);
		
		String s3="sangani";
		String s4="kaveri";
		System.out.println(s3+s4);
//		System.out.println(s.concat(10));
		System.out.println(s+10);
		System.out.println(10+20+s);
	}

}

package com.stringhandling;

public class CodePointAt {

	public static void main(String[] args) {
		String s1="Good Morning";
		System.out.println(s1.codePointAt(3));
		System.out.println(s1.codePointBefore(3));
		System.out.println(s1.codePointAt(0));
		System.out.println(s1.codePointCount(0, 3));
		System.out.println("***********************************");
		
		String a="valli";//l=108
		String b="vani"; //n=110 so 108 -110
		System.out.println(a.compareTo(b)); //-2
		
		String n1="Ivanshi"; //73
		String n2="ivanshi"; //105 so 73-105
		System.out.println(n1.compareTo(n2)); //-32
		System.out.println(n1.compareToIgnoreCase(n2));//0
		
		String s2="sri"; //length= 3
		String s3="sri Valli"; //length= 9
		System.out.println(s2.compareTo(s3));

	}

}

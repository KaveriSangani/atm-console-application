package com.stringhandling;

public class WaysOfCreating {
	public static void main(String args[]) {
		System.out.println("main method started");
		String s1="java";//String Literal
		String s2=new String();
		System.out.println(s2);
		String s3=new String("valli");//String with new object
		String s4="Sri"+" valli"; //String with concatenation
		String s5=s4; //String with re-assignment
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		System.out.println(s4);
		System.out.println(s5);
	}
}

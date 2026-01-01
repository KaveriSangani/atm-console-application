package com.stringhandling;

public class Stringbuffer {

	public static void main(String args[]) {
		System.out.println("main method started");
		String s=new String();
		System.out.println(s);
		
		StringBuffer sb=new StringBuffer();
		System.out.println(sb);
		
		System.out.println(sb.length());
		System.out.println(sb.capacity());
		
		StringBuffer sb1=new StringBuffer("java");
		System.out.println(sb1);
		System.out.println(sb1.capacity());
		
		StringBuffer sb2=new StringBuffer();
		sb2.append("sri valli");
		System.out.println(sb2);
		System.out.println(sb2.capacity());
		System.out.println("main method ended");
	}
	
}

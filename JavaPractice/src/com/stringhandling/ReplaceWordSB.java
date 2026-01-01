package com.stringhandling;

public class ReplaceWordSB {

	public static void main(String[] args) {
		String str="Hello world";
		StringBuilder sb=new StringBuilder(str);
		sb.replace(6, 11, "java");
		System.out.println(sb);

	}

}

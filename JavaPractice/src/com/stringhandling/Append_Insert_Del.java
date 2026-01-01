package com.stringhandling;

public class Append_Insert_Del {

	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer("java ");
		sb.append("Programming");
		sb.insert(5, "is ");
		System.out.println(sb);
		sb.delete(8, 19);
		System.out.println(sb);
		
	}

}

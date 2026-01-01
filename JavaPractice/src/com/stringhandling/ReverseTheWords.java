package com.stringhandling;

public class ReverseTheWords {

	public static void main(String[] args) {
		String str="How Are you";
		String[] str1=str.split(" ");
		StringBuffer sb=new StringBuffer();
		for(String s:str1) {
			StringBuffer sb1=new StringBuffer(s);
			sb.append(sb1.reverse()+" ");
		}
		System.out.println(sb);

	}

}

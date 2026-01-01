package com.stringhandling;

public class RemoveAllSpaces {

	public static void main(String[] args) {
		String str="I am learning java";
		String[] str1=str.split(" ");
		String r="";
		for(String s:str1) {
			r=r+s;
		}
		System.out.println(r);
	}

}

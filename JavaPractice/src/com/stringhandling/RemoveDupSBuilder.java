package com.stringhandling;

public class RemoveDupSBuilder {

	public static void main(String[] args) {
		String str="Programming";
		String str1=str.toLowerCase().trim();
		StringBuilder result=new StringBuilder();
		
		for(int i=0;i<str1.length();i++) {
			char c=str1.charAt(i);
			boolean isDuplicate=false;
			for(int j=0;j<result.length();j++) {
				if(result.charAt(j)==c) {
					isDuplicate=true;
					break;
				}
			}
			if(!isDuplicate) {
				result.append(c);
			}
		}
		System.out.println(result.toString());
	}
}


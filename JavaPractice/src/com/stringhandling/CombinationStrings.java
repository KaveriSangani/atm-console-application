package com.stringhandling;

public class CombinationStrings {

	public static void main(String[] args) {
		String str="abc";
		for(int i=0;i<str.length();i++) {
			for(int j=0;j<str.length();j++) {
//				if(j==i) {
//					continue;
//				}
				for(int k=0;k<str.length();k++) {
//					if(k==i||k==j) {
//						continue;
//					}
					if(i!=j && i!=k && j!=k) {
						System.out.println(""+str.charAt(i)+str.charAt(j)+str.charAt(k));
					}	
				}
			}
		}
	}
}
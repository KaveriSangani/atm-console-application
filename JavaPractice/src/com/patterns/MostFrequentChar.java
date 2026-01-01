package com.patterns;

import java.util.Scanner;
public class MostFrequentChar {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine().toLowerCase();
		int[] freq=new int[256];
		
		for(int i=0;i<str.length();i++) {
			freq[str.charAt(i)]++;
		}
		int maxCount=0;
		char maxChar=' ';
		for(int i=0;i<str.length();i++) {
			if(freq[str.charAt(i)]>maxCount) {
				maxCount=freq[str.charAt(i)];
				maxChar=str.charAt(i);
			}
		}
		System.out.println("Maximum count: "+maxCount);
		System.out.println("Maximum character: "+maxChar);
		
	}

}

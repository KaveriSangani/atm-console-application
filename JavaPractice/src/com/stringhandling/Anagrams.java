package com.stringhandling;

import java.util.Arrays;  
import java.util.Scanner;   

public class Anagrams {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s="SILENT";
		String s1="listen";
		s=s.toLowerCase();
		s1=s1.toLowerCase();
		char arr1[]=s.toCharArray();
		char arr2[]=s1.toCharArray();
		
		Arrays.sort(arr1); 
		Arrays.sort(arr2);
		if(Arrays.equals(arr1, arr2)) {
			System.out.println("Both are Anagrams"); 
		}
		else {
			System.out.println("Not Anagrams");
		}
		sc.close();
	}
}

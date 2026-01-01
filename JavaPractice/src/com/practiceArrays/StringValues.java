package com.practiceArrays;

import java.util.Scanner;

public class StringValues {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter row : ");
		int r=sc.nextInt();
		int c=sc.nextInt();
		String[][] names=new String[r][c];
		for(String[] a1:names) {
			for(String n:a1) {
				System.out.print(n+" ");
			}
			System.out.println();
		}

	}

}

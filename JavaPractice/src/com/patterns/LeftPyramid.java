package com.patterns;

import java.util.Scanner;

public class LeftPyramid {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		for(int i=1;i<size;i++) {
			int s=1;
			for(int j=1;j<=i;j++) {
				System.out.print(s);
				s++;
			}
			System.out.println();
		}

	}

}

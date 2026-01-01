package com.patterns;

import java.util.Scanner;

public class BottomRight {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		for(int i=1;i<=size;i++) {
			for(int j=1;j<i;j++) {
				System.out.print(" ");
			}
			for(int k=size;k>=i;k--) {
				System.out.print("*");
			}
			System.out.println();
		}

		

	}

}

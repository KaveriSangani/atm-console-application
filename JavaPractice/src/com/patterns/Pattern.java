package com.patterns;
import java.util.Scanner;
public class Pattern {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int rows=1;rows<n+1;rows++) {
			for(int col=1;col<=rows;col++) {
				System.out.print(" "+"*"+" ");
			}
			System.out.println();
		}
	}

}

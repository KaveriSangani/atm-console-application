package com.patterns;

import java.util.Scanner;

public class DaimondPattern {
	void main() {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print(j);
			}int s=i;
			for(int j=1;j<i;j++) {
				System.out.print(--s);
				
			}
			System.out.println();
		}
		
		for(int i=1;i<n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=n-i;j++) {
				System.out.print(j);
			}
			int s=n-i;
			for(int j=1;j<=n-i-1;j++) {
				System.out.print(--s);
			}
			System.out.println();
		}
	}
}

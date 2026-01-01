package com.patterns;

public class NumericalDiamond {
	public static void main(String args[]) {
		int n=5;int s=0;
		for(int i=1;i<n;i++) {
			for(int j=i;j<n;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print(++s +" ");
			}
			System.out.println();
		}
		for(int i=n-2;i>0;i--) {
			for(int j=i;j<n;j++) {
				System.out.print(" ");
			}
			s-=i+(i+1);
			for(int j=1;j<=i;j++) {
				System.out.print(++s +" ");
			}
			System.out.println();
		}
	}
}

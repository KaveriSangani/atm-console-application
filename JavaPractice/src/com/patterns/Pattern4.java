package com.patterns;

public class Pattern4 {

	public static void main(String[] args) {
		int n=5;
		int p=65;int s=0;
		for(int i=0;i<4;i++) {
			for(int j=0;j<=i;j++) {
				System.out.print((char)p+" ");
				p++;
			}
			System.out.println();
		}
	}
}

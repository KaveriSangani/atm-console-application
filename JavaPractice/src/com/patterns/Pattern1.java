package com.patterns;
import java.util.Scanner;
public class Pattern1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=1;i<n+1;i++) {
			for(int j=1;j<n+1;j++) {
				if((i+j)%2==0) {
					System.out.print("1"+" ");
				}
				else
					System.out.print("0"+" ");
			}
			System.out.println();
		}

	}

}

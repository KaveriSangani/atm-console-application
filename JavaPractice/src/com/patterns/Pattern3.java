package com.patterns;
import java.util.Scanner;
public class Pattern3 {
	static void pattern(int num) {
		int sum=0;
		for(int i=1;i<=num;i++) {
			for(int j=1;j<=i;j++) {
				sum++;
				System.out.print(sum+" ");
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		pattern(n);
		sc.close();
	}

}

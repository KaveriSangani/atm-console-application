package com.practiceArrays;

import java.util.Scanner;

public class MaxElement {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		int[] a=new int[size];
		for(int i=0;i<size;i++) {
			a[i]=sc.nextInt();
		}
		int max=a[0];
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max=a[i];
			}
			
		}
		System.out.println(max);
		sc.close();
	}

}

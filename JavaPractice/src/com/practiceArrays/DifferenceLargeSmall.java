package com.practiceArrays;

import java.util.Scanner;

public class DifferenceLargeSmall{
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		int[] arr=new int[size];
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		int large=arr[0];
		int small=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>large) {
				large=arr[i];
			}
			else if(arr[i]<small) {
				small=arr[i];
			}
		}
		int dif=large-small;
		System.out.println(dif);
		sc.close();
	}
}


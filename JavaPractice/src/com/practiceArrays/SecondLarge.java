package com.practiceArrays;

import java.util.Scanner;

public class SecondLarge {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int s=sc.nextInt();
		int[] arr=new int[s];
		for(int i=0;i<s;i++) {
			arr[i]=sc.nextInt();
		}
		int secLargest=arr[0];
		int largest=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>largest) {
				secLargest=largest;
				largest=arr[i];
			}
			else if(arr[i]>secLargest && arr[i]!=largest) {
				secLargest=arr[i];
			}
		}
		System.out.println(secLargest);

	}

}

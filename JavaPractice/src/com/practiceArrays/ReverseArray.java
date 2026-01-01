package com.practiceArrays;

import java.util.Scanner;

public class ReverseArray {
	private int id=10;
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		int arr[]=new int[size];
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
//		int i=0;int j=size-1;
//		while(i<j) {
//			int temp=arr[i];
//			arr[i]=arr[j];
//			arr[j]=temp;
//			i++;j--;
//		}
//		for(int k=0;k<size;k++) {
//			System.out.println(arr[k]+" ");
//		}
		for(int i=arr.length-1;i>=0;i--) {
			System.out.println(arr[i]);
		}
	}
	

}

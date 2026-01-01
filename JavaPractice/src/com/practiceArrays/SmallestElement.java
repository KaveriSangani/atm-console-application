package com.practiceArrays;

import java.util.Scanner;

public class SmallestElement {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("enter "+size+" elements");
		for(int i=0;i<size;i++) {//12 10 6 24 
			arr[i]=sc.nextInt();
		}
		int min=arr[0];
		for(int i=0;i<size;i++) {
			if(arr[i]<min) {
				min=arr[i];
			}
		}
		System.out.println("the smallest element is :"+min);

	}

}

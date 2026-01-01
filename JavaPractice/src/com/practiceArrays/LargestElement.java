package com.practiceArrays;

import java.util.Scanner;

public class LargestElement {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of the array..");
		int size=sc.nextInt();
		int[] arr=new int[size];
		System.out.println("enter "+size+" numbers: ");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("the array elements are ");
		int max=arr[0];
		for(int i=0;i<size;i++) {
			System.out.print(arr[i]+" ");
			if(arr[i]>max) {
				max=arr[i];
			}
		
		}
		System.out.println("the largest element is :"+max);
		sc.close();
	}

}

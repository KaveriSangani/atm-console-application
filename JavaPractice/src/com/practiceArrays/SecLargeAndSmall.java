package com.practiceArrays;

import java.util.Scanner;

public class SecLargeAndSmall {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		int[] arr=new int[size]; //5 7 2 9 1 
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		int secLargest=arr[0];
		int largest=arr[0];
		int secSmallest=Integer.MAX_VALUE;
		int smallest=Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>largest) {
				secLargest=largest;
				largest=arr[i];
			}else if(arr[i]>secLargest && arr[i]!=largest) {
				secLargest=arr[i];
			}
			if(arr[i]<smallest) {
				secSmallest=smallest;
				smallest=arr[i];
			}else if(arr[i]<secSmallest && arr[i]!=smallest) {
				secSmallest=arr[i];
			}
			
		}
		System.out.println("Second Smallest number is :"+secSmallest);
		System.out.println("Second Largest number is :"+secLargest);
		
		sc.close();
	}

}

package com.practiceArrays;

import java.util.Scanner;

public class FindDuplicates {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		int[] arr=new int[size];
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt(); //1 2 3 1 4 2 
		}
		System.out.println("Duplicate elements are : ");
		
		for(int i=0;i<size;i++) {
			int count=0;
			for(int j=0;j<size;j++) {
				if(arr[i]==arr[j]) {
					count++;		
				}
			}  
			if(count==1) {
				System.out.println(arr[i]+" ");
			}
		}
		sc.close();
	}
}












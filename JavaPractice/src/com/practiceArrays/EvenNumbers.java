package com.practiceArrays;

import java.util.Scanner;

public class EvenNumbers {

	public static void main(String[] args) {
		System.out.println("Enter a size ");
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		int[] arr=new int[size];
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		for(int n:arr) {
			if(n%2==0) {
				System.out.println(n);
			}
		}

	}

}

package com.practiceArrays;

import java.util.Scanner;

public class ReversingElements {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		int[] arr=new int[size]; //12 45 67 876 
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		int rev=0;
		for(int i=0;i<arr.length;i++) {
			int r=0;
			rev=arr[i];
			while(rev!=0) {
			int rem=rev%10;
			rev=rev/10;
			r =r*10+rem;
			}	
			System.out.print(r+" ");
		}
	}

}

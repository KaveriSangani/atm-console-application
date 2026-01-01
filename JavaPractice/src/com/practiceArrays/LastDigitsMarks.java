package com.practiceArrays;

import java.util.Scanner;

public class LastDigitsMarks {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size");
		int size=sc.nextInt();
		int[] arr=new int[size];
		for(int i=0;i<size;i++) { //78 83 92 74 97
			arr[i]=sc.nextInt();
		}
		int sum[]=new int[size];
		int total=0;
		int n=arr.length;
		for(int i=0;i<arr.length;i++) {
				int rem=arr[i]%10;
				if(rem>5) {
					int d=10-rem;
					sum[i]=arr[i]+d;
				}
				else {
					sum[i]=arr[i]-rem;
				}	
				total +=sum[i];
			}
		
		for(int i=0;i<sum.length;i++) {
			System.out.println(sum[i]);
		}
		double avg=(double)total/size;
		System.out.println("average marks :"+avg);
		System.out.println("total marks :"+total);
	}

}

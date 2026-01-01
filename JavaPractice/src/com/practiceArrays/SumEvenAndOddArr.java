package com.practiceArrays;

import java.util.Scanner;

public class SumEvenAndOddArr {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of an array");
		int s=sc.nextInt();
		int[] arr=new int[s];
		System.out.println("Enter elements of an array");
		for(int i=0;i<s;i++) {
			arr[i]=sc.nextInt();
		}
		int even=0,odd=0;
		for(int i=0;i<arr.length;i++) {
//			if(arr[i]%2==0) {
//				even +=arr[i];
//			}
//			else {
//				odd +=arr[i];
//			}
			even +=(arr[i]%2==0)?arr[i]:0;
			odd +=(arr[i]%2!=0)?arr[i]:0;
		}
		System.out.println("sum of even "+even);
		System.out.println("sum of odd "+odd);
		

	}

}

package com.practiceArrays;

public class RotateClockWise {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5};
		int d=2;
		int n=arr.length;
		int[] arr1=new int[n];
		int[] arr2=new int[n];
		for(int i=0;i<n;i++) {
			arr1[(i+d)%n]=arr[i];
		}
		for(int i=0;i<n;i++) {
			System.out.print(arr1[i]+" ");
		}
		System.out.println("*****************");
		System.out.println("left rotation");
		for(int i=0;i<n;i++) {
			arr2[i]=arr[(i+d)%n];
		}
		for(int i=0;i<n;i++) {
			System.out.print(arr2[i]+" ");
		}
 	}

}

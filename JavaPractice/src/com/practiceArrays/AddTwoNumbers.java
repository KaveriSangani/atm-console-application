package com.practiceArrays;

public class AddTwoNumbers {

	public static void main(String[] args) {
		int[] arr= {2,4,3};
		int[] arr1= {15,6,4};int rem=0;int r=0;
		int[] arr2=new int[arr.length];
		for(int i=0;i<arr.length;i++) {
			int a=arr[i]+arr1[i]+r;
			rem=a%10;
			r=a/10;
			arr2[i]=rem	;
		}
		for(int i=0;i<arr2.length;i++) {
			System.out.print(arr2[i]+" ");
		}
	}
}

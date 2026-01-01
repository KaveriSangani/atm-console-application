package com.practiceArrays;

public class RightRotation2D {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5};
		int s=arr.length;
		int[] arr1=new int[s];
		int[] arr2=new int[s];
		int b=2;
		for(int i=0;i<s;i++) {
			arr1[(i+b)%s]=arr[i];
		}
		for(int i=0;i<s;i++) {
			System.out.print(arr1[i]+" ");
		}
	}

}

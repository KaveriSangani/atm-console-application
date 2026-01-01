package com.practiceArrays;

public class LeftRotation2D {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5};
		int s=arr.length;
		int b=2;
		
		int[] arr1=new int[s];
		for(int i=0;i<s;i++) {
			arr1[i]=arr[(i+b)%s];
		}
		for(int i=0;i<s;i++) {
			System.out.print(arr1[i]+" ");
		}

	}

}

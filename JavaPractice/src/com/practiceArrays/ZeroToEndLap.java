package com.practiceArrays;

public class ZeroToEndLap {

	public static void main(String[] args) {
		int[] arr= {1,2,0,5,2,0,4,8,0};
		int len=arr.length;
		int[] arr1=new int[len];
		int s=0;
		for(int i=0;i<arr.length;i++) {
				if(arr[i]!=0) {
					arr1[s]=arr[i];
					s++;
				}
		}
//		for(int i=0;i<arr.length;i++) {
//			int a=0;
//			for(int j=0;j<arr.length;j++) {
//				if(arr[j]!=0) {
//					arr1[a]=arr[j];
//					a++;
//				}
//			}
//		}
		for(int i=0;i<arr1.length;i++) {
			System.out.print(arr1[i]+" ");
		}
	}

}

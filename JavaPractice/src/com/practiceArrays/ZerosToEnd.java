package com.practiceArrays;

public class ZerosToEnd {

	public static void main(String[] args) {
		int[] arr= {1,0,3,0,5,6};
		int[] arr2=new int[arr.length];
		int index=0;
		for(int i=0;i<arr.length;i++) {
//			int a=0;
//			for(int j=0;j<arr.length;j++) {
//				if(arr[j]!=0) {
//					arr2[a]=arr[j];
//					a++;
//				}
//			}
			
			if(arr[i]!=0) {
				arr2[index]=arr[i];
				index++;
			}
		}
		for(int i=0;i<arr2.length;i++) {
			System.out.print(arr2[i]+" ");
		}

	}

}

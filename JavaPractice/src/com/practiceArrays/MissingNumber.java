package com.practiceArrays;

import java.util.Arrays;

public class MissingNumber {

	public static void main(String[] args) {
		int[] arr= {1,2,3,6,5};
		Arrays.sort(arr);
		int index=arr.length-1;
		int sum=0;
		int arraySum=arr[index]*(arr[index]+1)/2;
		for(int i=0;i<arr.length;i++) {
			sum +=arr[i];
		}
		int missingNum=arraySum-sum;
		System.out.println(missingNum);
	}

}

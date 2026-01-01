package com.practiceArrays;

import java.util.Scanner;

public class ThirdLargest {

	public static void main(String[] args) {
		int[] arr= {5,8,2,9,1,10};
		int large=arr[0];
		int secLar=arr[0];
		int thirdLar=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>large) {
				thirdLar=secLar;
				secLar=large;
				large=arr[i];
			}
			else if(arr[i]>secLar && arr[i] !=large) {
				thirdLar=secLar;
				secLar=arr[i];
			}
			else if(arr[i]>thirdLar && arr[i]!=secLar && arr[i] != large) {
				thirdLar=arr[i];
			}
		}
		System.out.println(thirdLar);
	}
}

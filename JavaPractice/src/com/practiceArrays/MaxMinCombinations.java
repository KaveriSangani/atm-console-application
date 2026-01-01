package com.practiceArrays;


public class MaxMinCombinations {

	public static void main(String[] args) {
		int[] arr= {2,6,8,12,17,19,38,39};
		int n=arr.length-1;
		for(int i=0;i<arr.length/2;i++) {
			System.out.println(arr[n]+" "+arr[i]);
			n--;
		}
	
	}

}

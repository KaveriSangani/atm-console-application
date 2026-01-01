package com.practiceArrays;

public class FrequencyElements {

	public static void main(String[] args) {
		int[] arr= {1,2,3,2,3,1,3,1};
		boolean[] arr1=new boolean[arr.length];
		for(int i=0;i<arr.length;i++) {
			if(arr1[i]) {
				continue;
			}
			int count=1;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					count++;
					arr1[j]=true;
				}
			}
			System.out.println(arr[i]+" -> 	"+count);
		}
	}

}

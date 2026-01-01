package com.practiceArrays;

final class LeadersInArray {

	public static void main(String[] args) {
//		int[] arr= {1, 13,1, 15, 14, 13, 17, 18, 17};
		int[] arr= {1,34,87,89,12,20,5};
		int n=arr.length;
		int maxArray=arr[n-1];
		String m=maxArray+" ";
		for(int i=n-2;i>0;i--) {
			if(arr[i]>maxArray) {
				maxArray=arr[i];
				m +=maxArray;
				System.out.println(m+" ");
			}
		}

	}

}

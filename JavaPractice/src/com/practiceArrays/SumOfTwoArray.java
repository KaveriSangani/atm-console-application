package com.practiceArrays;

public class SumOfTwoArray {

	public static void main(String[] args) {
		int[] a1= {10,2,4,5};
		int[] a2= {20,3,6,7};
		int a1Length=a1.length;//4
		int a2Length=a2.length;//3
		int[] a3=new int[a1Length];
		for(int i=0;i<a1Length;i++) {
			a3[i]=a1[i]+a2[i];
		}
		
		for(int n:a3) {
			System.out.print(n+" ");
		}

	}

}

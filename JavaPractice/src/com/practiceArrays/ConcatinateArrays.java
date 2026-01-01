package com.practiceArrays;

public class ConcatinateArrays {

	public static void main(String[] args) {
		int[] a1= {10,2,4,5};
		int[] a2= {20,3,6};
		int[] a3=new int[a1.length+a2.length];
		for(int i=0;i<a1.length;i++) {
			a3[i]=a1[i];
		}
		for(int i=0;i<a2.length;i++) {
			a3[a1.length+i]=a2[i];
		}
		for(int n:a3) {
			System.out.print(n+" ");
		}

	}

}

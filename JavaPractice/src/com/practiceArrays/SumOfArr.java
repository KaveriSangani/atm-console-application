package com.practiceArrays;

import java.util.Scanner;

public class SumOfArr {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int row=sc.nextInt();
		int col=sc.nextInt();
		int[][] arr=new int[row][col];
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		int[] arr1=new int[row];
		for(int i=0;i<row;i++) {
			int sum=0;
			for(int j=0;j<arr[i].length;j++) {
				sum +=arr[i][j];
			}
			arr1[i]=sum;
		}
		for(int i=0;i<arr1.length;i++) {
			System.out.println(arr1[i]);
		}
	

	}

}

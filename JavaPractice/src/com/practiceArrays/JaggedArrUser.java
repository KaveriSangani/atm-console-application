package com.practiceArrays;

import java.util.Scanner;

public class JaggedArrUser {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the row size");
		int size=sc.nextInt();
		int[][] arr=new int[size][];
		for(int i=0;i<size;i++) {
			System.out.println("enter the no of columns");
			int col=sc.nextInt();
			
			arr[i]=new int[col];
			System.out.println("enter the row " +i+" no of "+col);
			for(int j=0;j<col;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		System.out.println("the jagged array is ");
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		

	}

}

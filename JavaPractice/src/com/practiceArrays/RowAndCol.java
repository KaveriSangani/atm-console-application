package com.practiceArrays;

import java.util.Scanner;

public class RowAndCol {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size");
		int size=sc.nextInt();
		int[][] arr= new int[size][size];
		System.out.println("enter elements");
		for(int i=0;i<size;i++) {
			for(int j=0;j<size;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		System.out.println("row sum ");
		for(int i=0;i<arr.length;i++) {
			int temp=0;
			for(int j=0;j<arr[i].length;j++) {
				temp +=arr[i][j];
			}System.out.println(i+"th row sum :"+temp);
		}
		System.out.println("column sum ");
		for(int i=0;i<arr.length;i++) {
			int sum=0;
			for(int j=0;j<arr[i].length;j++) {
				sum +=arr[j][i];
			}
			System.out.println(i +"th column sum :"+sum);
		}

	}

}

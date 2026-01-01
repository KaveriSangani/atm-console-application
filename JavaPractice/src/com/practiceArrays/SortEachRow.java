package com.practiceArrays;

import java.util.Scanner;

public class SortEachRow {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int s=sc.nextInt();
		int[][] arr=new int[s][s];
		for(int i=0;i<s;i++) {
			for(int j=0;j<s;j++) {
				arr[i][j]=sc.nextInt();
			}
		}       
		for(int i=0;i<arr.length;i++) {
			
			for(int j=0;j<arr[i].length-1;j++) {
				for(int k=0;k<arr[i].length-j-1;k++) {
					if(arr[i][k]>arr[i][k+1]) {
						int temp=arr[i][k];
						arr[i][k]=arr[i][k+1];
						arr[i][k+1]=temp;
					}
				}
			}
		}
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}

	}

}

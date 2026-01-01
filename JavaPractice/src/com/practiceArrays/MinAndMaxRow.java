package com.practiceArrays;

import java.util.Scanner;

public class MinAndMaxRow {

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
			int min=arr[i][0];
			int max=arr[i][0];
			for(int j=0;j<arr[i].length;j++) {
				
					if(arr[i][j]<min) {
						min=arr[i][j];
					}
					else if(arr[i][j]>max) {
						max=arr[i][j];
					}
				}
			System.out.println("Row "+(i+1)+" min= "+min+" max= "+max);
				
			}
		
		
		
//		

	}

}

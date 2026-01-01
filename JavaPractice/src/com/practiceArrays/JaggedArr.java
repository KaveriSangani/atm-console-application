package com.practiceArrays;

import java.util.Scanner;

public class JaggedArr {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
//		int size=sc.nextInt();
		int[][] arr=new int[3][4];//
		arr[0]=new int[3];// 0 1 2 
		arr[1]=new int[2];// 0 1 
		arr[2]=new int[4];// 0 1 2 3 
		arr[0][0]=5;
		arr[0][1]=10;
		arr[0][2]=15;
		
		arr[1][0]=25;
		arr[1][1]=20;
		
		arr[2][0]=30;
		arr[2][1]=40;
		arr[2][2]=25;
		arr[2][3]=50;
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		
		
	}

}

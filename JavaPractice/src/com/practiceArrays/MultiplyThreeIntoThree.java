package com.practiceArrays;

public class MultiplyThreeIntoThree {

	public static void main(String[] args) {
		int[][] arr1= {{1,0,0},{0,1,0},{0,0,1}};
		int[][] arr2= {{1,0,0},{0,1,0},{0,0,1}};
		for(int i=0;i<arr1.length;i++) {
			for(int j=0;j<arr2.length;j++) {
					int mul =arr1[i][j]*arr2[i][j];
				System.out.print(mul+" ");
			}
			System.out.println();
		}
		

	}

}

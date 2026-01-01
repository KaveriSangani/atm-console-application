package com.patterns;

import java.util.Scanner;

public class PascalTriangle {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		for(int i=0;i<num;i++) {
			int s=1;
			for(int j=0;j<num-i-1;j++) {
				System.out.print(" ");
			}
		
			for(int k=0;k<=i;k++) {
				
				System.out.print(s+" ");
				s=s*(i-k)/(k+1);
			}
			System.out.println();
		}
		
			
		

	}

}















//    1
//   1 1
//  1 2 1
// 1 3 3 1
//1 4 6 4 1
package com.practiceArrays;

import java.util.Scanner;

public class DuplicateArr {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		int[] arr=new int[size];
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
	
		for(int i=0;i<arr.length;i++) {//2 3 2 1
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
//					break;
					System.out.println(arr[i]+" ");
			}	

		  }
		
//		if(i==j) {
//				arr[count]=arr[i];
//				count++;
//			}
//			
//		}
//		for(int i=0;i<count;i++) {
//			System.out.print(arr[i]+" ");
//		}
//				
	}
}
}
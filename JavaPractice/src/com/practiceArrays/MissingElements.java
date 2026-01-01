package com.practiceArrays;

import java.util.Arrays;
import java.util.Scanner;

public class MissingElements {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] arr= {1,3,4,6,8};
		Arrays.sort(arr);
		
		for(int i=0;i<arr.length-1;i++) {
			int current=arr[i];
			int next=arr[i+1];
			if(current==next) {
				continue;
			}
			for(int j=current+1;j<next;j++) {
				System.out.print(j+" ");
			}
		}
		sc.close();
	}

}

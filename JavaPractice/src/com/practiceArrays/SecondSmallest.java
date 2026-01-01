package com.practiceArrays;

import java.util.Scanner;

public class SecondSmallest {

	public static void main(String[] args) {

		int[] arr= {12,3,5,7,19};
		int small=arr[0];
		int secSmall=arr[0];
		for(int i=0;i<arr.length;i++) 
		{
			if(arr[i]<small) {
				secSmall=small;
				small=arr[i];
			}
			else if(arr[i]<secSmall && arr[i]!=small) {
				secSmall=arr[i];
			}
		}
		System.out.println(secSmall);
	}

}

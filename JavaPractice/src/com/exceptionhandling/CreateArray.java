package com.exceptionhandling;

import java.util.Scanner;

public class CreateArray {

	public static void main(String[] args) {
		int[] arr=new int[5];
		try {
			arr[0]=10;
			arr[1]=20;
			arr[2]=30;
			arr[3]=40;
			arr[4]=50;
			arr[10]=120;
			throw new ArrayIndexOutOfBoundsException("invalid position");
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("give valid position only..");
		}
	}

}

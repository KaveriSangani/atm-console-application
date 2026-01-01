package com.exceptionhandling;

public class ExaceptionInArrays {

	public static void main(String[] args) {
		int[] arr=new int[5];
		try {
		arr[0] =5;
		arr[1]=7;
		arr[2]=9;
		arr[3]=8;
		arr[4]=2;
		arr[5]=7;
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		}
		catch(ArrayIndexOutOfBoundsException a) {
			System.out.println(a.toString());
			for(int i=0;i<arr.length;i++) {
				System.out.print(arr[i]+" ");
			}
			System.out.println();
		}
		finally {
			System.out.println("Final will always execute");
		}
		
	}

}

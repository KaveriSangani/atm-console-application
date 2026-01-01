package com.exceptionhandling;

public class Practice2 {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5,6};
		try {
			String s=null;
			System.out.println(s.length()); 
			System.out.println(arr[10]);
		}catch(NullPointerException ne) {
			System.out.println("null dot anything exception");
		}catch(ArrayIndexOutOfBoundsException ae) {
			System.out.println("take correct index");
		}
		
	}

}

package com.stringhandling;

public class GetBytes2 {

	public static void main(String[] args) {
		String s="Ivanshi";
		byte[] arrBytes=s.getBytes();
		
		int left=0;
		int right =arrBytes.length-1;
		byte temp=0;
		while(left<right) {
			temp=arrBytes[left];
			arrBytes[left]=arrBytes[right];
			arrBytes[right]=temp;
			left++;
			right--;
		}
		for(byte b:arrBytes) {
			System.out.print((char)b);
		}

	}

}

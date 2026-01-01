package com.experiments;

public class Multiply2Power5 {

	public static void main(String[] args) {
		int n=2;
		for(int i=1;i<5;i++) {
			n +=n; //4,8,16,32
		}
		System.out.println(n);
	}
}

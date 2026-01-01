package com.experiments;

public class Cars {

	public static void main(String[] args) {
		int n=15;
//		int rem=15/5;
//		System.out.println(rem+1);
		
		int rem=n/5;
		if(n%5==0) {
			System.out.println("if divisible "+rem);
		}
		else {
			System.out.println("if not divisible "+(rem+1));
		}

	}

}

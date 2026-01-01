package com.PracticeChatgpt;

import java.util.Scanner;

public class TechNumber {
	static void isTechNum(int n) {
		int rem=0;int org=n;
		int digits = String.valueOf(n).length();
		System.out.println(digits);
		if(digits%2==0) {
			int d=digits/2;
			int lastDigits =(int)Math.pow(10,d);
			System.out.println(lastDigits);
			while(n>0) {
				rem +=n%lastDigits;
				n=n/lastDigits;
			}
			System.out.println(rem);
			int squ=45*45;
			System.out.println(squ);
			if(org==squ) {
				System.out.println("it is a tech number");
			}
			else {
				System.out.println("it is not tech number");
			}
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		isTechNum(n);
		
	}

}

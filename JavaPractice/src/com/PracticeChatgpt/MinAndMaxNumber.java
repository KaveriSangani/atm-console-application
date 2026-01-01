package com.PracticeChatgpt;
import java.util.Scanner;
public class MinAndMaxNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int maxdigit=0;
		int mindigit=9;
		while(n>0) {
			int digit=n%10;
//			if(digit>maxdigit) {
//				maxdigit=digit;
//			}
//			if(digit<mindigit) {
//				mindigit=digit;
//			}
			maxdigit=Math.max(maxdigit,digit);
			mindigit=Math.min(mindigit, digit);
			n=n/10;
		}
		System.out.println("largest number is :"+maxdigit);
		System.out.println("smallest number is :"+mindigit);
		sc.close();
	}
}

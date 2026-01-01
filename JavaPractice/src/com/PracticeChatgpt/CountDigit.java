package com.PracticeChatgpt;
import java.util.Scanner;
public class CountDigit {
	
	static void digitCounter(int num) {
		int count=0;
		while(num>0) {
			int rem=num%10;
			count++;
			num=num/10;
		}
		System.out.println(count);
	}
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		digitCounter(n);
	}
}

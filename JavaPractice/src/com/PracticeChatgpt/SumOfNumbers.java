package com.PracticeChatgpt;
import java.util.Scanner;
public class SumOfNumbers {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		int original=n;
		while(n>0) {
			int f=1;
			int rem=n%10;
			for(int i=1;i<=rem;i++){
//				int j=1;
				f=f*i;
//				f=j;
//				System.out.println(j=j*i);
			}
			sum+=f;
			System.out.println(f);
			n=n/10;
//			sum+=rem;
		}
		if(sum==original) {
		System.out.println(sum+" is a strong number");
		}
		else {
			System.out.println(sum+" is not a strong number");
		}
	}
}

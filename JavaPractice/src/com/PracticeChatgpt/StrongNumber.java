package com.PracticeChatgpt;
import java.util.Scanner;
public class StrongNumber {
	static void strongFibonacci(int num) {
		 int org=num;
		int sum=0;
		while(num>0) {
			int f=1;
			int rem=num%10;
			for(int i=1;i<=rem;i++) {
				f =f*i;
			}
			sum+=f;
			num=num/10;
			
		}
		System.out.println(sum);
		if(org==sum) {
			System.out.println("it is a strong number");
		}
		else {
			System.out.println("it is not a strong number");
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		strongFibonacci(num);
		sc.close();
	}
}

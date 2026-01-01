package com.PracticeChatgpt;
import java.util.Scanner;
public class PerfectNumber {
	static void checkPerfect(int num) {
		int sum=0;
		for(int i=1;i<=num/2;i++) {
			if(num%i==0) {
				sum+=i;
				System.out.println(i);
			}
//			System.out.println(sum);
		}
		if(sum==num) {
			System.out.println("Is a Perfect Number");
		}
		else {
			System.out.println("Not a Perfect Number");
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		checkPerfect(n);
		sc.close();
	}

}

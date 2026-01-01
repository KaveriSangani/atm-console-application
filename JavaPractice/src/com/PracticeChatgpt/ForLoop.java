package com.PracticeChatgpt;

import java.util.Scanner;

public class ForLoop {
	static boolean isPrime(int num) {
		boolean status=false;
		for(int i=2;i<=num/2;i++) {
			if(num%i!=0) {
				status=true;
			}
		}
		return status;
	}
	static void primeRange(int n1,int n2) {
		for(int i=n1;i<=n2;i++) {
			boolean prime=true;
			if(i<=1) {
				prime=false;
			}else {
				for(int j=2;j<=i/2;j++) {
					if(i%j==0) {
						prime =false;
						break;
					}
			   }
			}
			if(prime) {
				System.out.print(i+" ");
			}
		}
	}
	static void isArmstrongNum(int num2) {
		int count=0; int org=num2;
		while(num2>0) {
			int rem=num2%10;
			num2=num2/10;
			count++;
		}
		int sum=0;int temp=org;
		while(org>0) {
			int rem=org%10;
			sum +=(int)Math.pow(rem,count);
			org=org/10;
		}
		if(sum==temp) {
			System.out.println("is a armstrong number");
		}else {
			System.out.println("not a armstrong num");
		}
	}
	static void reverseNum(int n) {
		int rev=0;
		for(int i=0;i<n+1;i++) {
			rev=n%10;
			n=n/10;
			System.out.println("reverse a number is "+rev);
		}
		
	}
	static void fibonacciSeries(int fib) {
		int a=0;int b=1;
		System.out.print(a+" "+b+" ");
		for(int i=2;i<fib;i++) {
			int c=a+b;
			a=b;
			b=c;
			System.out.print(c+" ");
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		boolean prime=isPrime(num);
		if(prime) {
			System.out.println("is a prime number");
		}else {
			System.out.println("is not a prime number");
		}
		int n1=sc.nextInt();
		int n2;
		primeRange(n1,n2=sc.nextInt());
		int num2=sc.nextInt();
		isArmstrongNum(num2);
		int n=sc.nextInt();
		reverseNum(n);
		int fib=sc.nextInt();
		fibonacciSeries(fib);
	}

}

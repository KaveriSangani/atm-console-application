package com.Practice;
import java.util.Scanner;
public class Fibonacci {
	static int a=0;
	static int b=1;
	static int c=0;
	static int sum=1;
	static void printFibonacci(int num) {
		for(int i=2;i<=num;i++) {
			c=a+b;
			
			
			a=b;
			b=c;
//			System.out.print(sum);
//			System.out.println(sum+=c);
			sum +=c;
		}
		System.out.print(c+" ");
//		System.out.println(sum);
	}
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
//		System.out.print(a+" ");
//		System.out.print(b+" ");
		printFibonacci(n);
		sc.close();
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
//*****************************Prime Number*************************************
//	static void isPrime(int num) {
//		if(num<=1) {
//			System.out.println("not is Prime");
//		}
//		for(int i=2;i<=num/2;i++) {
//			if(num%i==0) {
//				System.out.println("is not a gh3prime number");
//				return;
//			}
//		
//		}
//		System.out.println("Is a prime");
//	}
//	public static void main(String args[]) {
//		Scanner sc=new Scanner(System.in);
//		int n=sc.nextInt();
//		isPrime(n);
//	}
	
//*********************************Reverse number*************************	

//	static int reverse=0;
//	static void ReverseNum(int num) {
//		while(num>=1) {
//			int rem=num%10;
//		    System.out.print(rem);
//			num=num/10;	
//		}
//		
//	}
//	public static void main(String args[]) {
//	Scanner sc=new Scanner(System.in);
//	int a=sc.nextInt();
//	ReverseNum(a);
//	sc.close();
//	}
}

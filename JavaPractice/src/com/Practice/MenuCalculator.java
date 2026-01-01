package com.Practice;
import java.util.Scanner;
public class MenuCalculator {
	static void addition(int a,int b) {
		int c=a+b;
		System.out.println(c);
	}
	static void subtract(int a,int b) {
		int c=a-b;
		System.out.println(c);
	}
	static void multiply(int a,int b) {
		int c=a*b;
		System.out.println(c);
	}
	static void divide(int a,int b) {
		if(b==0) {
			System.out.println("error");
		}
		else {
		int c=a/b;
		System.out.println(c);
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		System.out.println("which operation you want! 1.add, 2.sub, 3.mul, 4.div");
		int n=sc.nextInt();
		if(n==1) {
			addition(a,b);
		}
		else if(n==2) {
			subtract(a,b);
		}
		else if(n==3) {
			multiply(a,b);
		}
		else if(n==4) {
			divide(a,b);
		}
		else {
			System.out.println("out of data");
		}
		sc.close();
	}

}

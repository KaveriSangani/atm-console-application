package com.PracticeChatgpt;
import java.util.Scanner;
public class SunnyNumber {
	static boolean isPerfectSquare(long x) {
		if(x<0)
			return false;
		long r=(long)Math.sqrt(x);
		return r*r ==x ||(r+1)*(r+1)==x;
	}
	static void checkSunny(long n) {
		if(n<0) {
			System.out.println("not a sunny number(negetive input).");
			return;
		}
		long candidate=n+1;
		if(isPerfectSquare(candidate)) {
			System.out.println(n+" is a sunny number");
		}
		else {
			System.out.println(n+" is not a sunny number");
		}
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		long n=sc.nextLong();
		checkSunny(n);
		sc.close();
		}

	}



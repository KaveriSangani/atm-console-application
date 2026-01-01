package com.exceptionhandling;

import java.util.Scanner;

public class ExceptionPractice1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int a=sc.nextInt();
		System.out.println("enter b number");
		int b=sc.nextInt();
		try {
			int c=a/b;
			String str="ivanshi";
			System.out.println(str.charAt(c));
		}
		catch(ArithmeticException | NullPointerException | ArrayIndexOutOfBoundsException e) {
			System.out.println(e.toString());
		}
	}

}

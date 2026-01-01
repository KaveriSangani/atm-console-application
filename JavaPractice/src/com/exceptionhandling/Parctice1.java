package com.exceptionhandling;

import java.util.Scanner;

public class Parctice1 {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		String str="valli";
		try {
			int c=100/a;
			System.out.println(c);
		}catch(ArithmeticException ae) {
			System.out.println(ae.getMessage());
		}
		try {
			int val=Integer.parseInt(str);
			System.out.println(val);
		}catch(NumberFormatException ne) {
			System.out.println(ne.toString());
		}
		sc.close();
	}
}

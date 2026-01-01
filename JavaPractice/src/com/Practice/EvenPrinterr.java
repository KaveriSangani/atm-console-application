package com.Practice;
import java.util.Scanner;

public class EvenPrinterr {
	static Scanner sc=new Scanner(System.in);
	static int n;
	static void getInput() {
		System.out.println("give the number");
		n=sc.nextInt();
	}
	static void printEven() {
		for(int i=1;i<=n;i++) {
			System.out.println(2*i);
		}
	}
	public static void main(String args[]) {
		getInput();
		printEven();
	}
}

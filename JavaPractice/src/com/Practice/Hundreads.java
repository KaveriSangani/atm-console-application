package com.Practice;
import java.util.Scanner;
public class Hundreads {
	static void counting(int num) {
		if(num>100) {
			int h=num/100;
			System.out.println(h);
			int f=num-h*100;
			int fifty=f/50;
			System.out.println(fifty);
			int t=f-fifty*50;
			int tens=t/10;
			System.out.println(tens);
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println("give a number");
		sc.close();
		counting(n);
		}
    }
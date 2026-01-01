package com.Practice;
import java.util.Scanner;
public class Book {
	static void booksold(double org,double dis){
		double finals=org*dis;
		System.out.println(finals);
	}
	public static void main(String[] args) {
//		System.out.println("hello sir1 which book you want");
		Scanner sc=new Scanner(System.in);
//		String AutherName=sc.next();
//		System.out.print("autherName "+AutherName);
//		String BookTitle=sc.next();
//		System.out.println("Booktitle "+ BookTitle);
		System.out.println("How much price?");
		double amount=sc.nextDouble();
		double percentage=0.05;
		booksold(amount,percentage);
		
		
		
		
		
	}

}

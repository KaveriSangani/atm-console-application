package com.exceptionhandling;

import java.util.Scanner;

public class CustomizeException{

	public static void main(String[] args) throws IvanshiException {
		Scanner sc=new Scanner(System.in);
		int age=sc.nextInt();
		if(age<18) {
			throw new IvanshiException("you given wrong age");
		}
		else {
			System.out.println("you are elibible for ");
		}
		
	}

}


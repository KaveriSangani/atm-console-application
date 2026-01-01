package com.exceptionhandling;

import java.util.Scanner;

public class CustomizedExcep2 {
	static class InvalidNumberException extends Exception{
		InvalidNumberException(String msg){
			super(msg);
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try {
			int n=sc.nextInt();
			if(n>100) {
				throw new InvalidNumberException("Invalid number");
			}
			else {
				System.out.println("valid number");
			}
		} 
		catch(InvalidNumberException e) {
			System.out.println("ivalid");
		}

	}

}

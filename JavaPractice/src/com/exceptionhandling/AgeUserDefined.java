package com.exceptionhandling;

import java.util.Scanner;

public class AgeUserDefined {
	static class InvalidAgeException extends Exception{
		InvalidAgeException(String msg){
			super(msg);
		}
	}
	public static void main(String[] args) throws InvalidAgeException {
		Scanner sc=new Scanner(System.in);
		int age=sc.nextInt();
		if(age<18) {
			throw new InvalidAgeException("Invalid Age");
		}
		else {
			System.out.println("Eligible to Vote");
		}

	}

}

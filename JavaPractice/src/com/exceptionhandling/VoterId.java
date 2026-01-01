package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class VoterId {
	static class InvalidGenderException extends Exception{
		InvalidGenderException(String msg){
			super(msg);
		}
	}
	static class InvalidInputException extends Exception{
		InvalidInputException(String msg){
			super(msg);
		}
	}
	static class InvalidAgeException extends Exception{
		InvalidAgeException(String msg){
			super(msg);
		}
	}

	public static void main(String[] args) throws InvalidGenderException, InvalidInputException, InvalidAgeException {
		Scanner sc=new Scanner(System.in);
		try {
		String name=sc.nextLine();
		char gender=sc.next().charAt(0);
		if(gender!='M' && gender!='F') {
			throw new InvalidGenderException("Invalid Gender! please Enter 'M' for Male or'F' for Female");
		}
		int age=sc.nextInt();
		if(age<0 && age>120) {
			throw new InvalidInputException("Please Age Entered. please enter a valid age between 0 to 120");
		}
		else if(age<18) {
			throw new InvalidAgeException("People with above 17 years are eligible.");
		}
		System.out.println("Application Successfully Captured for "+name);
		
		}catch(InputMismatchException e) {
			System.out.println("please enter correct input");
		}
		finally {
			System.out.println("Thank you");
		}
		
	}

}

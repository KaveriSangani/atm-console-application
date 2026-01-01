package com.exceptionhandling;

class NegativeValueException extends Exception {
	public NegativeValueException(String msg) {
		super(msg);
	}
}
public class AgeCheck {
	public static void main(String[] args) {
		try {
			int age = -5; // You can take input as well

			if (age < 0) {
				throw new NegativeValueException("Age cannot be negative!");
			} else {
				System.out.println("Valid Age");
			}

		} catch (NegativeValueException e) {
			System.out.println(e.getMessage());
		}
	}
}

package com.exceptionhandling;

import java.util.Scanner;

class NegativeNumberException extends Exception{
	NegativeNumberException(String msg){
		super(msg);
	}
}
public class OwnCreationEx {
	public static void main(String arg[]) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		try {
			if(num<0) {
				throw new NegativeNumberException("number not be a negative");
			}
			else {
				System.out.println("Valid Number");
			}
		}catch(NegativeNumberException ne) {
			System.out.println(ne.getMessage());
		}
	}

}

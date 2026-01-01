package com.exceptionhandling;

import java.util.Scanner;

public class NegativeNumException {
	static class NegativeNumberException extends Exception{
		NegativeNumberException(String msg){
			super(msg);
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try{
			int num=sc.nextInt();
			if(num<0) {
				throw new NegativeNumberException("NegativeNumberException: number cannot be negative");
			}
			else {
				System.out.println(num*num);
			}
		}
		catch(NegativeNumberException n) {
			System.out.println(n.getMessage());
		}
		finally {
			sc.close();
		}
		
	}

}

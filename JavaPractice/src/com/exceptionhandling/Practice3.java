package com.exceptionhandling;

import java.util.Scanner;

public class Practice3 {
	static class DivisionByZeroException extends Exception{
		DivisionByZeroException(String msg){
			super(msg);
		}
	}
	public static void main(String[] args) throws DivisionByZeroException{
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		if(b==0) {
		throw new DivisionByZeroException("cannot divide by zero");
		}
		else {
			System.out.println(a/b);
		}
		sc.close();
	}

}

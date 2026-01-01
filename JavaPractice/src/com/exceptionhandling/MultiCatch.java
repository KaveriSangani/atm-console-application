package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MultiCatch {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try {
			int a=sc.nextInt();
			int b=sc.nextInt();
			System.out.println(a/b);
		}catch(ArithmeticException ae) {
			System.out.println("divided by zero");
		}catch(InputMismatchException ie) {
			System.out.println(ie.toString());
		}
		catch(Exception e) {
			System.out.println(e.toString());
		}finally {
			System.out.println("Excecution completed");
		}

	}

}

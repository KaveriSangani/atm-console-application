package com.exceptionhandling;

import java.util.Scanner;

public class MultipleSameCatches {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try {
			int b=10/0;
			String a="ivanshi";
			System.out.println(a.charAt(b));
			
		}
	
		catch(ArithmeticException ae) {
			System.out.println(ae.toString());
		}
//		catch(NullPointerException ne) {
//			System.out.println(ne.getMessage());
//		}
		catch(Exception e) {
			System.out.println(e.toString());
		}
		finally {
			sc.close();
			System.out.println("hello");
		}

		
		
		System.out.println("main method ended1");
		System.out.println("main method ended2");
		

	}
}

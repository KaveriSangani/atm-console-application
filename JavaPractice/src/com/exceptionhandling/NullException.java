package com.exceptionhandling;

public class NullException {
	public static void main(String args[]) {
		try {
			String str=null;
			System.out.println(str.length());
		}
		catch(NullPointerException ne) {
			System.out.println(ne.toString());
		}
			catch(ArithmeticException ae) {
			System.out.println(ae.getMessage());
		}
	}


}

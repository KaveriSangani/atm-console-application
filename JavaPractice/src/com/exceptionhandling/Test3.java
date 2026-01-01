package com.exceptionhandling;

public class Test3 {
	static int method() {
		try {
		    int a = 10 / 0; // throws exception
		}
		finally {
		    return 5;
		}

	}
	public static void main(String[] args) {
		
		System.out.println(method());
	}

}

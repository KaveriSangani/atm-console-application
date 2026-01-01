package com.stringhandling;

import java.util.Scanner;

public class Form {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter username");
		String uname=sc.next();
		sc.nextLine();
		System.out.println("enter password");
		String password=sc.nextLine();
		if(uname.equalsIgnoreCase("SriValli") && password.equals("Valli123")) {
			System.out.println("welcome admin");
		}
		else {
			System.err.println("Invalid user credentials...");
		}
		sc.close();
	}
}

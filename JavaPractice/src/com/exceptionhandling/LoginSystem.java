package com.exceptionhandling;

import java.util.Scanner;

public class LoginSystem {
	static class LoginBlockedException extends Exception{
		LoginBlockedException(String msg){
			super(msg);
		}
	}
	public static void main(String[] args) throws LoginBlockedException {
		Scanner sc=new Scanner(System.in);
		final String userName="Valli";
		final String password="Valli123";
		int count=0;
			while(true) {
				System.out.println("enter username");
				String name=sc.nextLine();
				System.out.println("enter password");
				String passwrd=sc.nextLine();
				if(name.equals(userName) && passwrd.equals(password)) {
					System.out.println("Login successfully");
					break;
				}
				else {
					count++;
					System.out.println("Invalid credentials ");
				}
				if(count==3) {
					throw new LoginBlockedException("Account blocked due to 3 failed login attempts");
				}
			}
		

	}

}

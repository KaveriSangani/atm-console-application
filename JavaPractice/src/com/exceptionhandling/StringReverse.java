package com.exceptionhandling;

import java.util.Scanner;

public class StringReverse {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		try {
			if(str==null) {
				throw new NullPointerException("String is null");
			}
			String str1="";
			for(int i=str.length()-1;i>=0;i--) {
				str1=str1+str.charAt(i);
			}
			System.out.println("reversed string "+ str1);
		}
		catch(NullPointerException e) {
			System.out.println(e.getMessage());
		}
		finally {
			sc.close();
		}
	}

}

package com.experiments;

import java.util.Date;

public class PrintingMethods {
	// %b-->boolean
	//%c-->character
	//%d-->integer (or) decimal
	//%e -->Scientific Notation
	//%f -->floating point
	// %tc --> complete date and time provided by jvm before that u must import import.java.util.Date
	// %n --> NewLine
	//	%% --> prints the character %
	
	public static void main(String[] args) {
		boolean isJavaFun=true;	
		char grade='A';	
		int year=2025; 
		float pi=3.14159f;  
		String s="valli";
		Date now=new Date();
		
		System.out.printf("Is java is simple? %b%n ",isJavaFun,"(boolean)"); //in string %b%n in place its printing true as same as below
		System.out.printf("first letter: %c%n",grade,("char"));
		System.out.printf("which year is this %d%n",year,("Integer"));
//		System.out.printf("give value in scientific : %e%n"+pi); error why
		System.out.printf("Value ofn pi: %f%n",pi);
		System.out.printf("pi up to 2 decimals : %.2f%n",pi);
		System.out.printf("current date and time :%tc%n",now);
		System.out.printf("hello %s%n",s);
		System.out.printf("Linen 1: hello good evening all %nLine 2: how Are you %n");
		System.out.printf("Discount is :50%%%n");
	}

}

package com.Practice;
import java.util.Scanner;

public class Palindrome {
    static Scanner sc=new Scanner(System.in);
    static int number=sc.nextInt();
    int reverse=0;
    int original=number;
    static void isPalindrome() {
    	Palindrome p=new Palindrome();
    	while(number>0) {
    		int rem=number%10;
    		p.reverse=p.reverse*10+rem;
    		number=number/10;
    	}
    	
    	if(p.original==p.reverse) {
    		System.out.println(p.original+" is a Palindrome");
    	}
    	else {
    		System.out.println(p.original+" is not a palindrome");
    	}
    }
	public static void main(String[] args) {
	isPalindrome();
	}

}

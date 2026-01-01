package com.PracticeChatgpt;
import java.util.Scanner;
public class ReverseNumber {
	static int reverse(int num) {
		int rev=0;
		while(num>0) {
			int rem=num%10;
			rev=rev*10+rem;
			num=num/10;
//			System.out.print(rem);
		}
		return rev;	
	}
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	int result=reverse(n);
	System.out.println(result);
	sc.close();
	
	}

}

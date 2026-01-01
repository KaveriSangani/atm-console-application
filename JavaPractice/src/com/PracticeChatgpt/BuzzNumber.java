package com.PracticeChatgpt;
import java.util.Scanner;
public class BuzzNumber {
	static void isBuzz(int num) {
		if(num%7==0) {
			System.out.println("it is a buzz number");
		}
		int rem=0;
		while(num>0) {
			rem=num%10;
			break;
		}
		if(rem==7) {
			System.out.println("it is a buzz number");
		}
		else {
			System.out.println("it is not a buzz number");
		}
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		isBuzz(num);

	}

}

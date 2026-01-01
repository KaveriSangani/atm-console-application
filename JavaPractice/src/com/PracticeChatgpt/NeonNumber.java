package com.PracticeChatgpt;
import java.util.Scanner;
public class NeonNumber {
	static void isNeon(int num) {
		int org=num;
		int squ=num*num;
		int rem=0;
		while(squ>0) {
			rem +=squ%10;
			squ=squ/10;
		}
		if(rem==org) {
			System.out.println("it is neon number");
		}
		else {
			System.out.println("it is not aneon number");
		}
	}
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int num=sc.nextInt();
	isNeon(num);
	}

}

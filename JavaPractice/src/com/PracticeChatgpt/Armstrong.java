package com.PracticeChatgpt;
import java.util.Scanner;
public class Armstrong {
	static void isArmstrong(int num) {
		int original=num;
		int digits=0;
		int temp=num;
		int arm=0;
		while(num>0) {
			num/=10;
			digits++;
			}
		while(temp>0) {
			int rem=temp%10;
		    arm+=(int)Math.pow(rem,digits);
			temp/=10;
		}
		if(original==arm) {
			System.out.println("Is a an Armstrong Number");
		}
		else {
			System.out.println("Not an Armstrong Number");
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		isArmstrong(n);
		sc.close();
		}  
	
	
}

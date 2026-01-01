package com.PracticeChatgpt;
import java.util.Scanner;
public class SumOfDigits {
	static int digitSum(int num) {
		while(num>10) {
			int sum=0;
			while(num>0) {
				sum +=num%10;
				num=num/10;
			}
			num=sum;
		}
		return num;
//		System.out.println(total);
	}
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int num=sc.nextInt();
	int result=digitSum(num);
	System.out.println(result);
	sc.close();
	}
}

package com.PracticeChatgpt;
import java.util.Scanner;
public class CountEvenOdd {
	static void checkEvenOdd(int num) {
		int even=0;
		int odd=0;
		while(num>0) {
			int rem=num%10;
			num=num/10;
			if(rem%2==0) {
				even++;
			}
			else {
				odd++;
			}
		}
		System.out.println(even);
		System.out.println(odd);
	}
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	checkEvenOdd(n);
	System.out.println();
	sc.close();
	}

}

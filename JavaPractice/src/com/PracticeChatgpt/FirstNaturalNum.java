package com.PracticeChatgpt;
import java.util.Scanner;
public class FirstNaturalNum {
	void firstNaturals(int num) {
		int sum=(num*(num+1))/2;
//		int even=num*(num+1);
//		int odd=num*num;                                
		//		  or //int odd=(int)Math.pow(n,2);
//		System.out.println(odd);
//		System.out.println(even);
		System.out.println(sum);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		FirstNaturalNum fn=new FirstNaturalNum();
		fn.firstNaturals(n);
	}

}

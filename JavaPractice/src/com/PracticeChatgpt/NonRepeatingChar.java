package com.PracticeChatgpt;
import java.util.Scanner;
public class NonRepeatingChar {
	static void repeatingChar(String str) {
		int[] freq=new int[256];
		
		for(int i=0;i<str.length();i++) {
			freq[str.charAt(i)]++;
		}
		for(int i=0;i<str.length();i++) {
			if(freq[str.charAt(i)]==1) {
				System.out.print(str.charAt(i));
			}
		}
	}
	static void harshadNumber(int num) {
		System.out.println("Take the number");
		int count=0;
		int result=num;
		while(num>0) {
			count+=num%10;
			num=num/10;
		}
		System.out.println(count);
		if(result%count==0) {
			System.out.println("it is harshad number");
		}
		else {     
			System.out.println("it is not a harshad number");
		}
	}
	static void SumOfHarshadNumber(int n) {
		
		for(int i=1;i<=n;i++) {
			int sum=0;
			int remain=i;
		while(remain>0) {
			sum+=remain%10;
			remain=remain/10;
		}
		if(i%sum==0) {
			System.out.print( i+" ");
		}
		}
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Give the String");
//		String str=sc.nextLine();
		int num=sc.nextInt();
//		harshadNumber(num);
		SumOfHarshadNumber(num);
//		repeatingChar(str);
		sc.close();
	}

}












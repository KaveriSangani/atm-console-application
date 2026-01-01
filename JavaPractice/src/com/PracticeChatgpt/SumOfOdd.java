package com.PracticeChatgpt;
import java.util.Scanner;
public class SumOfOdd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int count=0;
		sc.close();
		int rev=0;
		for(int i=1;i<=n;i++) {
			if(i%2==0) {
				rev++;
			}
			else {
				count+=i;
				
			}
		}
		System.out.println(count);
	}

}

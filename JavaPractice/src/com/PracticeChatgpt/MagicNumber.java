package com.PracticeChatgpt;
import java.util.Scanner;
public class MagicNumber {
	void isMagicNum(int n) {
		
//	***********************************************************
		
		int sum=n;
		while(sum>9) {
			int temp=0;
			while(sum>0) {
				temp+=sum%10;
				sum=sum/10;
			}
			sum=temp;
		}
		if(sum==1) {
			System.out.println("it is a magic number");
		}
		else {
			System.out.println("it is not a magic number");
		}
		
	}
	
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		MagicNumber m=new MagicNumber();
		m.isMagicNum(n);
	}

}

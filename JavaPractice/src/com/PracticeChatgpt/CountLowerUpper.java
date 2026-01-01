package com.PracticeChatgpt;
import java.util.Scanner;
public class CountLowerUpper {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		int countupper=0;
		int countlower=0;
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(Character.isUpperCase(ch)) {
			countupper++;	
			}
			else if(Character.isLowerCase(ch)) {
			countlower++;
			}
			else {
				System.out.println("there is no character");
			}
		}
		System.out.println(countupper);
		System.out.println(countlower);
		sc.close();
	}
}

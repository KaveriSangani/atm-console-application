package com.PracticeChatgpt;
import java.util.Scanner;
public class CountingString {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String input=sc.nextLine();
		input=input.toLowerCase();
		int count=0;
		int num=0;
		int special=0;  int con=0;
		for(int i=0;i<input.length();i++) {
			char ch=input.charAt(i);
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
				count++;
			}
			else if(ch=='1'||ch=='2' ||ch=='3' ||ch=='4' ||ch=='5' ||ch=='6' ||ch=='7' ||ch=='8' ||ch=='9' ||ch=='0') {
				num++;
			}
			else if(ch=='!' ||ch=='@' ||ch=='#' ||ch=='$' ||ch=='%' ||ch=='^' ||ch=='&' ||ch=='*') {
				special++;
			}
			else {
				con++;
			}
		}
		System.out.println("vowels: "+count);
		System.out.println("Digits :"+num);
		System.out.println("Special Characters :"+special);
		System.out.println("consonents :"+con);
	}

}

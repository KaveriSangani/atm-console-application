package com.PracticeChatgpt;
import java.util.Scanner;
public class ReverseTheWords {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String original=str;
		String reverse="";
		String[] words=str.split(" ");
		StringBuilder reversed=new StringBuilder();

		for(int i=words.length-1;i>=0;i--) {
//			System.out.print(words[i]+" ");
			reversed.append(words[i]).append(" ");
		}
//		for(int j=1;j<=words.length;j++) {
//			for(int i=original.length()-1;i>=0;i--) {
//				reverse'=original.charAt(i);
//			}
//		}
		System.out.println("Reversed Number is :");
		System.out.println(reversed.toString().trim());
		sc.close();
				
	}
}

//package com.PracticeChatgpt;
//import java.util.Scanner;
//public class DuplicateChar {
//	static void removeDuplicate(String str) {
////		String result="";
//		StringBuilder result=new StringBuilder();
//		for(int i=0;i<str.length();i++) {
//			char ch=str.charAt(i);
//			if(result.indexOf(String.valueOf(ch))==-1) { //or if(!result.contains(String.valueOf(ch)){ result+=ch;}
//				result.append(ch);
//			}
//		}
//		System.out.println(result.toString());
//	}
//	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		String str=sc.nextLine();
//		removeDuplicate(str);
//		sc.close();
//	}
//}

//package com.PracticeChatgpt;
//import java.util.*;
//
//public class DuplicateChar {
//	static void removeDuplicate(String str) {
//		Set<Character> set = new LinkedHashSet<>();
//		for (char c : str.toCharArray()) {
//			set.add(c);
//		}
//		StringBuilder result = new StringBuilder();
//		for (char c : set) {
//			result.append(c);
//		}
//		System.out.println("after removing duplicates " + result.toString());
//	}
//
//	public static void main(String args[]) {
//		Scanner sc=new Scanner(System.in);
//		String str=sc.nextLine();
//		removeDuplicate(str);
//	}
//}




// without case sensitive ***************************************************************
package com.PracticeChatgpt;
import java.util.*;
public class DuplicateChar{
	static void removeDuplicate(String str) {
		StringBuilder result=new StringBuilder();
		String seen="";
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			char chLower=Character.toLowerCase(ch);
			if(seen.indexOf(chLower)==-1) {
				seen+=chLower;
				result.append(ch);
			}
		}
		System.out.println(result.toString());
	}
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		removeDuplicate(str);
		sc.close();
	}
}

package my.Practice;
import java.util.Scanner;
public class NoRtrnWithArg2 {
	static void countVowOrCon(String str) {
		int vowels=0;int consonants=0;int digits=0;int space=0;int symbols=0;
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch>='a' && ch<='z') {
				if(ch=='a' ||ch=='e' ||ch=='i' ||ch=='o' ||ch=='u') {
					vowels++;
				}
				else {
					consonants++;
				}
				
			}
			else if(ch>='0' && ch<='9') {
				digits++;
			}
			else if(ch==' ') {
				space++;
			}
			else {
				symbols++;
			}
		}
		System.out.println("vowels: "+vowels);
		System.out.println("consonants: "+consonants);
		System.out.println("digits: "+digits);
		System.out.println("space: "+space);
		System.out.println("symbols: "+symbols);
	}
	static void countWords(String str) {
		int words=0;
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch>='a' && ch<='z') {
				words++;
			}
		}
		System.out.println("words: "+ words);
	}
	static void isPalindrome(String str) {
		String rev="";
		String original=str;
		for(int i=str.length()-1;i>=0;i--) {
			rev += str.charAt(i);
		}
		System.out.println(rev);
		if(original.equals(rev)) {
			System.out.println(original+" is a palindrome");
		}
		else {
			System.out.println(original+" is not a palindrome");
		}
	}
	static void vowelsWithStar(String str) {
		String vowels="";
		String Original=str;
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if("AEIOUaeiou".indexOf(ch)!=-1) {
				vowels+="*";
			}
			else {
				vowels+=ch;
			}
		}
		System.out.println("original String "+Original);
		System.out.println("After replacing the vowel with * : "+vowels);
	}
	static void upperToLower(String str) {
		String original=str;
		StringBuilder result=new StringBuilder();
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(Character.isLowerCase(ch)) {
				result.append(Character.toUpperCase(ch));
			}
			else if(Character.isUpperCase(ch)){
				result.append(Character.toLowerCase(ch));
			}
			else {
				result.append(ch);
			}
		}
		System.out.println(result);
	}
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String str1=sc.nextLine().toLowerCase();
		countVowOrCon(str);
		countWords(str);
		isPalindrome(str1);
		vowelsWithStar(str);
		upperToLower(str);
	}
}
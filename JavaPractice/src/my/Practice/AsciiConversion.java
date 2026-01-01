package my.Practice;
import java.util.Scanner;
public class AsciiConversion {
	static void AsciiConvert(char c,int n) {
		int a=c;
		char ch=(char)n;
		System.out.println(a+" "+ch);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		char ch=sc.next().charAt(0);
		int n=sc.nextInt();
		AsciiConvert(ch,n);
		sc.close();
	}

}

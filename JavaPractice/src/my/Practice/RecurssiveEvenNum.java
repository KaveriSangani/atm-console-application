package my.Practice;
import java.util.Scanner;

public class RecurssiveEvenNum {
	static boolean printEvenNum(int n) {
		if(n>100) {
			return true;
		}
		if(n%2==0) {
			System.out.println(n);
		}
		return printEvenNum(n+1);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		printEvenNum(n);
		
	}

}

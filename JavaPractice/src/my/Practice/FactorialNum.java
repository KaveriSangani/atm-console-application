package my.Practice;

import java.util.Scanner;

public class FactorialNum {
	static void factorialNumber(int num) {
		int sum=1;
		int i=num;
		while(i>0) {
			sum=sum*i;
			i--;
		}
		System.out.println(sum);
	}
	static void countDigits(int n) {
		int temp=n;int count=0;
		while(n>0) {
			int r=n%10;
			n=n/10;
			count++;
		}
		System.out.println(count);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		factorialNumber(num);
		int n=sc.nextInt();
		countDigits(n);
	}

}

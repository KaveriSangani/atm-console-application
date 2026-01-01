package my.Practice;

import java.util.Scanner;

public class BinaryToDecimal {
	void method1() {
		System.out.println("hello");
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int sum=0,i=0;
		int num=sc.nextInt();//101011
		int org=num;		
		while(org>0) {		
			int rem=org%10;//1010->0
			if(rem==1) {
				sum =sum+(int)Math.pow(2,i);				
			}
			i++;
			org=org/10;
			}
		System.out.println(sum);
		new BinaryToDecimal().method1();
	}
}

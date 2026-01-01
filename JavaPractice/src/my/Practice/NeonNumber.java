package my.Practice;

import java.util.Scanner;

public class NeonNumber {
	static boolean isNeonNum(int num) {
		boolean status=false;
		int org=num;
		int squ=num*num;int rem=0;
		while(squ>0) {
			rem +=squ%10;
			squ=squ/10;
		}
		if(rem==org) {
			status=true;
		}
		return status;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		boolean neon=isNeonNum(num);
		if(neon) {
			System.out.println("the is neon number");
		}else {
			System.out.println("not a neon number");
		}
	}

}

package my.Practice;

import java.util.Scanner;

public class ChocolateShop {
	public static void chocolates(int choco) {//5
		int org=choco;//5
		int temp=0;int rem=0;
		while(choco>0) {
			temp +=choco%5;
			choco=choco/5;
		}
		int t=temp;
		t=t*3;
		org=org+t;
		int wrapper=0;
		while(org>0) {
			wrapper +=org%3;
			org =org/3;
		}
		
		System.out.println(org);
		System.out.println(wrapper);
//		rem =temp/3;
//		System.out.println(rem);//1*3=8
		rem=rem/3;
		
//		System.out.println(t);1
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int choco=sc.nextInt();
		chocolates(choco);

	}

}

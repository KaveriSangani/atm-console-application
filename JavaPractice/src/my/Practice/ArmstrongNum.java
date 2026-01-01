package my.Practice;

import java.util.Scanner;

public class ArmstrongNum {
	static void isArmstrong(int num) {
		int org=num;
		int temp=num;
		int count=0;int sum=0;
		while(num>0) {
			int rem=num%10;
			num=num/10;
			count++;
		}
			while(temp>0) {
				int arm =temp%10;
				int rev=1;
				for(int i=1;i<=count;i++) {
					rev *=arm;
				}
				sum +=rev;
				temp=temp/10;
				
			}
			System.out.println(sum);
			if(sum==org) {
				System.out.println("it is a armstrong number");
			}else {
				System.out.println("it is not a armstrong number");
			}
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		isArmstrong(num);

	}

}

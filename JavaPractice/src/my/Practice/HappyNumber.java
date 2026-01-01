package my.Practice;

import java.util.Scanner;

public class HappyNumber {
	static void isHappyNum(int num) {
		int sum=0;
		while(num>9) {
			int temp=0;
			int sq=0;
			while(num>0) {
				temp =num%10;
				sq +=temp*temp;
				num=num/10;
			}
			num=sq;
			sum=sq;
		}
		System.out.println(sum);
		if(sum==1) {
			System.out.println("it is a happy number");
		}
		else {
			System.out.println("not a happy number");
		}
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		isHappyNum(num);

	}

}

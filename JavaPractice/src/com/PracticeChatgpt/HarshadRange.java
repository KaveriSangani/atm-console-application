package com.PracticeChatgpt;
import java.util.Scanner;
public class HarshadRange {
	static void findHarshad(int num) {
		int org=num;
		for(int i=1;i<=num;i++) {
			int temp=i;
			int rem=0;
			while(temp>0){
				rem +=temp%10;
				temp=temp/10;
			}
			if(i%rem==0) {
				System.out.println(i);
			}
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		findHarshad(num);

	}

}

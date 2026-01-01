package my.Practice;

import java.util.Scanner;

public class MagicNum {
	static boolean isMagic(int num) {
		int sum=num;
		boolean status=false;
		while(sum>9) {
			int temp=0;
			while(sum>0) {
				temp +=sum%10;
				sum=sum/10;
			}
			sum =temp;
		}
		if(sum==1) {
			status=true;
		}
		return status;
		}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		boolean magic=isMagic(num);
		if(magic) {
			System.out.println("is a magic number");
		}
		else {
			System.out.println("not a magic number");
		}
	}

}

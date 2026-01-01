package my.Practice;

import java.util.Scanner;

public class GreatestDivisor {
	static void greatestDiv(int num1,int num2) {
		int num= num1>num2?num1:num2;
		
//		for(int i=2;i<=num;i++) {
//			if(num1%i==0) {
//				System.out.println(i+" ");
//			}
//		}
//		System.out.println("**************");
//		for(int j=2;j<=num2/2;j++) {
//			if(num2%j==0) {
//				System.out.println(j+" ");
//			}
//		}
		
		int gcd=0;
		int f2=0;
		for(int i=2;i<=num/2;i++) {
			
			if(num1%i==0 && num2%i==0) {
				gcd=i;
			}
		}
		System.out.println(gcd);
	
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		greatestDiv(num1,num2);

	}

}

package my.Practice;

import java.util.Scanner;

public class PrimeInAlpha {
	static boolean isPrime(int num) {
		if(num<=1) {
			return false;
		}
	
		for(int i=2 ;i*i<=num;i++) {
			if(num%i==0) {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num1=sc.nextInt(); //1
		int num2=sc.nextInt(); //26
		num1=num1+1;
//		while(num1<=num2) {
//			if(isPrime(num1)) {
//					char ch=(char)(num1+64);
//					System.out.println(ch+" "+num1);
//				}
//			num1++;
//			}
		
		int n=sc.nextInt();
		while(num1<=num2) {
			if(isPrime(n)) {
				char ch=(char)(n+64);
				System.out.println(ch+" "+n);
			}
			else {
				System.out.println("not a prime");
			}
			num1=num1+num2;
		}
		
		
			
		}
	}



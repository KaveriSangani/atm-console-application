package my.Practice;

import java.util.Scanner;

public class PrimeN1ToN2 {
	public static boolean isPrime(int num) {
		if(num<=1) {
			return false;
		}
		for(int i=2;i*i<=num;i++) {
			if(num%i==0) {
				return false;
			}
			
		}
		return true;
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		int num=n1+1;
		while(num<n2) {
			if(isPrime(num)) {
				System.out.println(num+" ");
				
			}
			num++;
		}

	}
}

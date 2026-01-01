package my.Practice;

import java.util.Scanner;

public class PrimeNumber {
	static boolean isPrime(int num) {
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
		int num=sc.nextInt();
//		isPrime(num);
		int org=num;//19687347
		int count=0;int n=0;
		while(num>0) {
			int rem=num%10;
			num=num/10;
			count++;
		}
		int temp=org;int val=0;
		while(count>0) {
			int s=(int)Math.pow(10, count);
			org=temp;//35467
		while(org>0) {
			n=org%s;
			if(isPrime(n)) {
				System.out.println(n+" ");
			}
			org=org/s;
			
		
		  }
		count--;
		
		}
	}
}

package my.Practice;

import java.util.Scanner;

public class TwinPrime {
	static boolean isPrime(int n) {
		if(n<2)
			return false;
		for(int i=2;i<=n/2;i++) {
			if(n%i==0)
				return false;
		}
		return true;
	}
	static void printTwinPrime(int s,int e) {
		for(int i=s;i<=e-2;i++) {
			if(isPrime(i) && isPrime(i+2)) {
				System.out.println("("+i+","+(i+2)+")");
			}
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int s=sc.nextInt();
		int e=sc.nextInt();
		printTwinPrime(s,e);
		
		if(isPrime(s) && isPrime(e) && Math.abs(s-e)==2) {
			System.out.println(s+","+e+" are twin primes");
		}
		else {
			System.out.println(s+","+e+" are not a twin primes");
		}
	}

}

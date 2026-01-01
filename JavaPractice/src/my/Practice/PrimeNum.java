package my.Practice;

import java.util.Scanner;

public class PrimeNum {
	static boolean isPrime(int n,int i) {
		if(n<=1) {
			return false;
		}
		if(i>n/2) {
			return true;
		}
		if(n%i==0) {
			return false;
		}	
		return isPrime(n,i+1);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		sc.close();
		if(isPrime(n,2)) {
			System.out.println(n+" is a prime number");
		}
		else {
			System.out.println(n+" is not a prime number");
		}

	}

}

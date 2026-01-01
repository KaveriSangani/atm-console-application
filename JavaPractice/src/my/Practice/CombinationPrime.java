package my.Practice;

import java.util.Scanner;
public class CombinationPrime {
	static boolean isPrime(int a,int b) {
		
		for(int i=2;i<=a/2;i++) {
			if(a%i==0)
				return false;
		}
		return true;
	}
	static void printCombination() {
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int range=sc.nextInt();
		int a=1;
		int b=1;
		printCombination();
		while(a<=range) {
			if(isPrime(range,b)) {
				
			}
		}
		
	}

}

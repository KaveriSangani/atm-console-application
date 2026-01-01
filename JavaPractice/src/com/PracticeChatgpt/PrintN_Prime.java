package com.PracticeChatgpt;
import java.util.Scanner;

class PrintN_Prime {
	
	 PrintN_Prime(){
		
	}
	 int id=10;
	static {
		
	}
	{
		
	}
	final  class Primenumbers{
		
	}
	 void prime() {
		 
	 }
	// function to check if a number is prime
    static boolean isPrime(int x) {
        if (x <= 1) return false;
        for (int i = 2; i * i <= x; i++) {
            if (x % i == 0) return false;
        }
        return true;
    }
	
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();   // number of primes to print
        System.out.println("First " + n + " prime numbers:");
        int prime=0;
        int count = 0;   // how many primes found
        int num = 2;     // start checking from 2

        while (count < n) {
            if (isPrime(num)) {
                prime=num;
                count++;
            }
            num++;
        }System.out.print(prime + " ");

        sc.close();
    }

    
}

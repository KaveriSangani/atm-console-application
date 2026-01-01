package my.Practice;

import java.util.Scanner;

public class NthPrime {
	static void primeOfNth(int n) {
		int count=0;int num=1;int nthprime=0;
		while(count<n) {
			num++;
			int fact=0;
			for(int j=1;j<=num;j++) {
				if(num%j==0) {
					fact++;
				}
			}
		if(fact==2) {
			count++;
			nthprime=num;
			System.out.print(nthprime+" ");
		}
		
		}
		
		
	}
	
	static void nthFib(int fib) {
		int a=0;int b=1;
		int c=0;
//		System.out.println(a+" "+b+" ");
		for(int i=0;i<fib;i++) {
			c=a+b;
			a=b;
			b=c;
			
		}
		System.out.println(c);
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		primeOfNth(n);
		int f=sc.nextInt();
		nthFib(f);
	}

}

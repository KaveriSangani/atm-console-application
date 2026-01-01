package my.Practice;

import java.util.Scanner;

public class AlternativePrime {
	static void alterPrime(int n) {
		int count=0;int num=1;int pos=0;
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
			pos++;
			if(pos%2!=0) {
				System.out.print(num+" ");
			}
			
			
		}
		}
		
		
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		alterPrime(num);

	}

}

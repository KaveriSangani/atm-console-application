package my.Practice;

import java.util.Scanner;

public class EvenOrOdd {
	static void isEvenOrOdd(int n1,int n2) {
		for(int i=n1;i<=n2;i++) {
			if(i%2==0) {
				System.out.print(i+" ");
			}
		}
		System.out.println();
		for(int i=n1;i<=n2;i++) {
			if(i%2==1){

				System.out.print(i+" ");
			}
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		isEvenOrOdd(n1,n2);
	}

}

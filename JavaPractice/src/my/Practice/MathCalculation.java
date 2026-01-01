package my.Practice;
import java.util.Scanner;
public class MathCalculation {
	static void sum(int a,int b){
		int sum=a+b;
		System.out.println(sum);
	}
	static void subtraction(byte b,byte c) {
		byte dif=(byte)(b-c);
		System.out.println(dif);
	}
	static void product(short a,short b) {
		short mul=(short)(a*b);
		System.out.println(mul);
	}
	static void division(long a,long b) {
		long div=a/b;
		System.out.println(div);
	}
	static void squareAndCube(int num) {
		int square=num*num;
		int cube=num*num*num;
		System.out.println("square is :"+square+","+"cube is : "+cube);
	}
	static void factorial(int num) {
		int fac=1;
		for(int i=1;i<=num;i++) {
			fac=fac*i;		
		}
		System.out.println(fac);
	}
	static void multiplicationTable(int num) {
		System.out.println(num);
		for(int i=1;i<=10;i++) {
			int mul=i*num;
			System.out.println(num+" x "+i+" = "+mul);
		}
	}
	static void largeOrSmall(int a,int b) {
		if(a>b) {
			System.out.println(a+" is largest number and "+b+" is smallest number ");
		}
		else {
			System.out.println(b+" is largest number and "+a+" is smallest number ");
		}
	}
	
	static void isPrime(int num) {
		int sum=0;int count=0;
		boolean prime=true;
		for(int i=2;i<=num/2;i++) {
			if(num%i==0) {
				prime=false;
				break;
			}
		}
		if(prime) {
		System.out.println(num+" is a prime number");
		}
		else {
			System.out.println(num+" is not a prime number");
		 }
	 }
	 static void isPalindrome(int num) {
		int rev=0;
		int original=num;
		while(num>0) {
			int rem=num%10;
			rev=rev*10+rem;
			num=num/10;
		}
		System.out.println(rev);
		if(original==rev) {
			System.out.println(rev+" is a palindrome number");
		}
		else {
			System.out.println(rev+" is not a palindrome number");
		}
	 }
	 static void isArmstrong(int num) {
		 int rev=0; int original=num;
		 int count=0;
		 while(num>0) {
			 int rem=num%10;
			 count=count+1;
			 num=num/10;
		 }
		 int org=original;
		 while(original>0) {
			 int r=original%10;
			 rev+=Math.pow(r,count);
			 original=original/10;
		  }
		 System.out.println(rev);
		 if(org==rev) {
			 System.out.println(rev+" is a Armstrong number");
		 }
		 else {
			 System.out.println(rev+" is not a Armstrong number");
		 }
	 }
	 static void fibonacciSeries(int num) {
		 int a=0;int b=1;
		 System.out.print(a+" "+b+" ");
		 for(int i=2;i<num;i++) {
			 int c=a+b;
			 a=b;
			 b=c;
			 System.out.print(c+" ");
		 }
		
	 }
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int a=sc.nextInt();
	int b=sc.nextInt();
	int num=sc.nextInt();
	sum(a,b);subtraction((byte)a,(byte)b);product((short)a,(short)b);division(a,b);
	squareAndCube(a);
	factorial(b);
	multiplicationTable(a);
	largeOrSmall(a,b);
	isPrime(b);
	isPalindrome(num);
	isArmstrong(num);
	fibonacciSeries(b);
	}

}

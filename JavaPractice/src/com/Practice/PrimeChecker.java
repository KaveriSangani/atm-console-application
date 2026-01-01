package com.Practice;

public class PrimeChecker{
	public static void main(String args[]) {
//		
		PrimeChecker pc=new PrimeChecker();
		pc.printResult(127);
	}
	static boolean isPalindrome(int num) {
		int original=num;
		int reversed=0;
		while(num>0) {
			int rem=num%10;
			reversed=reversed*10+rem;
			num=num/10;
		}
		return original==reversed;
	}
	void printResult(int number) {
		if(isPalindrome(number)) {
			System.out.println(number+" is a palindrome");
		}
		else {
			System.out.println(number+" is not a palindrome");
		}
			
	}
	
	
	
	
	
//	void findGreatest(int a,int b,int c) {
//		if(a>=b) {
//			if(a>=c) {
//				System.out.println(a+" is greater");
//			}
//			else {
//				System.out.println(c+" is greater");
//			}
//		}
//		else {
//			System.out.println(b+" is greater");
//		}
//	}
//	static void start(int num1,int num2,int num3) {
//		PrimeChecker pc=new PrimeChecker();
//		pc.findGreatest(num1,num2,num3);
//	}
	
	

//	static boolean isPrime(int num){
//		if(num<=1) {
//			return false;
//		}
//		for(int i=2;i<=num/2;i++) {
//			if(num%i==0) {
//				return false;
//			}
//		}
//		return true;
//	}
//	void printResult(int number) {
//		if(isPrime(number)) {
//			System.out.println(number+" is not prime");
//		}
//		else {
//			System.out.println(number+" is prime");
//		}
//	}
//	public static void main(String args[]){
//		PrimeChecker pc=new PrimeChecker();
//pc.printResult(5);		
//	}
	
}

//public class VisitCounter {
//	static int count;
//	VisitCounter(){
//			count++;
//	}
//	static void printCount() {
//		System.out.println("total visitors "+ count);
//	}
//	
//	public static void main(String[] args) {
//		VisitCounter vc=new VisitCounter();
//		VisitCounter vc1=new VisitCounter();
//		VisitCounter vc2=new VisitCounter();
//		VisitCounter vc4=new VisitCounter();
//		
//		printCount();
//
//	}
//
//}

//public class NumberProcessor{
//	void checkEvenOdd(int num) {
//		if(num%2==0) {
//			System.out.println(num+" is even");
//		}
//		else {
//			System.out.println(num+" is odd");
//		}
//	}
//	static void process()
//	{
//		NumberProcessor np=new NumberProcessor();
//		np.checkEvenOdd(10);
//		np.checkEvenOdd(7);
//	}
//	public static void main(String args[]) {
//		process();
//	}
//}
//public class MathHelper{
//	static void add(int a,int b) {
//		int c=a+b;
//		System.out.println(c);
//	}
//	static void subtract(int a,int b) {
//		int c=a-b;
//		System.out.println(c);
//	}
//	static void multiply(int a,int b) {
//		int c=a*b;
//		System.out.println(c);
//	}
//	static void divide(int a,int b) {
//		if(b==0) {
//			System.out.println("cannot divide by zero");
//		}
//		else {
//			System.out.println(a/b);
//		}
//		
//		
//		
//	}
//	public static void main(String args[]) {
//	  add(5,7);
//	  subtract(7,2);
//	  multiply(7,5);
//	  divide(10,0);
//	}



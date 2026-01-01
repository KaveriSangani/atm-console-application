package com.Practice;

public class SimpleInterest {
	int Principal=5000;
	int rate=5;
	int time=3;
	int monthly=3*12;
	static void calSimpleInterest() {
		SimpleInterest s=new SimpleInterest();
		System.out.println("print simple interest in years");
		double si=(s.Principal*s.rate*s.time)/100;
		System.out.println(si);
		System.out.println("print simple interest in monthly");
		double siM=(s.Principal*s.rate*s.monthly)/100;
		System.out.println(siM);
	}
	public static void main(String Args[]) {
		calSimpleInterest();
	}
}

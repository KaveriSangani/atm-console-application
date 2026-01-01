package com.Practice;

public class LabPrgm5 {
	int num1=10;
	int num2=2;
	static LabPrgm5 b=new LabPrgm5();
	static void Multiply() {
		int mul=b.num1*b.num2;
		System.out.println(mul);
		b.divide();
	}
	void divide() {
		double div=num1/num2;
		System.out.println(div);
//		Multiply();
	}
	public static void main(String args[]) {
//		LabPrgm5 b= new LabPrgm5();
//		b.divide();
		Multiply();
		
	}

}

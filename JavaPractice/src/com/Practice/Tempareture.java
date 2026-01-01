package com.Practice;
public class Tempareture {
	static int celsius=60;
	static int fah=50;
	static void celsiusToFahrenheit(){
		double f=((celsius*(9/5))+32);
		System.out.println(f);
	}
	void fahrenheitToCelsius() {
		double c=((fah-32)*(5/9));
		System.out.println(c);
		celsiusToFahrenheit();
	}
	public static void main(String args[]) {
		
		Tempareture tem=new Tempareture();
		tem.fahrenheitToCelsius();
	}
}	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

//	static int a = 200;
//	static int b = 500;
//
//	void instanceMethod() {
//		a = 100;
//		System.out.println("hello instance class");
//		System.out.println(a);
//		
//	}
//	static void staticMethod() {
//		b=30;
//		System.out.println(b);
//		System.out.println("Hello static block");
//	}
//	public static void main(String[] args) {
//		a=10;
//		System.out.println(a+b);
//		System.out.println("hello main method");
//		Labprgm3 l=new Labprgm3();
//		l.instanceMethod();
//		staticMethod();
//	}
//}




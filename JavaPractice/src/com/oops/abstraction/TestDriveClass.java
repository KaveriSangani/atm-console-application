package com.oops.abstraction;

public class TestDriveClass {

	public static void main(String[] args) {
		System.out.println("main method stared ");
		TestA a=new TestA();
		a.method1();
		a.method2();
		a.method3();
		a.method4();
		a.method5();
		a.method6();
		 
		TestAbstract ab=new TestB();
		ab.method1();
		ab.method2();
		ab.method3();
		ab.hello();
		
		
		
		TestIn1 in=new TestC();
		in.method1();
		
	}

}

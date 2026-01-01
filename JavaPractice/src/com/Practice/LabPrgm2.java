package com.Practice;
public class LabPrgm2 {
	int ab=10;
	static void method1() {
		System.out.println("Printing Method1");	
	}
	static void method2() {
		System.out.println("Printing Method2");
//		method1(); 
		
	}
	void Hello1(){
	    System.out.println("Printing instance method1");
//	    method2();
	    LabPrgm2 l2=new LabPrgm2();
	    ab=12;
	    System.out.println(ab);
	    
	}
	
	void Hello2(){
		System.out.println("Printing instance method2");
//		Hello1();
		ab=100;
		System.out.println(ab);
		
	}
	
	public static void main(String[] args) {
		LabPrgm2 a=new LabPrgm2();
//		LabPrgm2.method1();
//		a.ab=15;
//		System.out.println(a.ab);
//	    LabPrgm2 p=new LabPrgm2(); 
//		p.ab=150;
//	    LabPrgm2 p=new LabPrgm2(); 
//		System.out.println(p.ab);
		a.Hello1();
		
		
	}

}

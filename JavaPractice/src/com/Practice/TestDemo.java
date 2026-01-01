package com.Practice;

public class TestDemo {
	static TestDemo t=new TestDemo();
	static {
		System.out.println("Hello static block1");
	}
	
	static{
		System.out.println("hello static");
	}
	{
		System.out.println("hlo instance");
	}
	public static void main(String[] args) {
		System.out.println("hlo main method");
	}

}

package com.practiceinheritance;
  


class Teacher{
	public void method1() {
		System.out.println("main method started");
	}
}
class Student1 extends Teacher{
	@Override
	public void method1() {
		System.out.println("main method started");
	}
}
public class School {

	public static void main(String args[]) {
		
	}
}

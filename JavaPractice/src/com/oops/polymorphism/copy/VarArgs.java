package com.oops.polymorphism.copy;

public class VarArgs {
	void addition() {
		System.out.println("add with no-args...");
	}
	void addition(int... a) {
		int sum=0;
		for(int a1:a) {
			sum =sum+a1;
		}
		System.out.println(sum);
	}
	void main() {
		System.out.println("main method started..."); 
		addition();
		addition(10,20);
		addition(10,20,30);
		addition(10,20,30,40);
		addition(10,20,30,40,50);
		addition(10,20,30,40,50,60);
	}
}

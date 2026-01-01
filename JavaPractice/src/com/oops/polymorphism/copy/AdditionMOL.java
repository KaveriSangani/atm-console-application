package com.oops.polymorphism.copy;

public class AdditionMOL {
	void addition() {
		System.out.println("no arg method :"+ (5+3));
	}
	void addition(float i,float j) {
		System.out.println("float i and float j "+(i+j));
	}
	void addition(int i,int j) {
		System.out.println("int i and int j "+(i+j));
	}
	void addition(int i,float j) {
		System.out.println("int i and float j "+(i+j));
	}
	void addition(float i,int j) {
		System.out.println("float i and int j "+(i+j));
	}
	void main(String[] args) {
		addition();
		addition(5,78);

	}

}
